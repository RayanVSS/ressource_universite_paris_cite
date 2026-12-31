#include <stdlib.h>
#include <stdio.h>
#include <assert.h>

int
partition(int *a, int lo, int hi)
{
    int pivot = a[lo];
    int i = lo - 1;
    int j = hi + 1;
    int t;
    while(1) {
        do {
            i++;
        } while(a[i] < pivot);

        do {
            j--;
        } while(a[j] > pivot);

        if(i >= j)
            return j;

        t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}

void
quicksort(int *a, int lo, int hi)
{
    int p;

    if(lo >= hi)
        return;

    p = partition(a, lo, hi);
    quicksort(a, lo, p);
    quicksort(a, p + 1, hi);
}

int
main(int argc, char **argv)
{
    long n;
    int *a;

    if(argc != 2)
        goto usage;

    n = strtol(argv[1], NULL, 10);
    if(n <= 0)
        goto usage;

    a = malloc(n * sizeof(int));

    unsigned long long s = 0;
    for(int i = 0; i < n; i++) {
        s = s * 6364136223846793005ULL + 1442695040888963407;
        a[i] = (int)((s >> 33) & 0x7FFFFFFF);
    }

    quicksort(a, 0, n - 1);

    for(int i = 0; i < n - 1; i++) {
        assert(a[i] <= a[i + 1]);
    }

    free(a);
    return 0;

 usage:
    printf("Usage : %s n\nCe programme n'affiche rien ; this is a feature, not a bug.", argv[0]);
    return 1;
}
