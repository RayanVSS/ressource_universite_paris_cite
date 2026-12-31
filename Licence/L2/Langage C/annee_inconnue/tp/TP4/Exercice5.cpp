//
// Created by Alexis on 24/02/2024.
//
#include <stdio.h>

void sort(int *t, size_t start, size_t end) {
    //On crée une variable tmp qui va nous permettre de nous faire l'échange
    int tmp;
    // Pour chaque n allant de (N − 1) inclus à 1 exclu
    for (size_t n = end - 1; n > start; n--) {
        // Pour i allant de 0 inclus à n exclu
        for (size_t i = start; i < n; i++) {
            // Si t[i] > t[i + 1], échanger les contenus de positions i et i + 1.
            if (t[i] > t[i + 1]) {
                tmp = t[i];
                t[i] = t[i + 1];
                t[i + 1] = tmp;
            }
        }
    }
}


#include <stdio.h>

void sort_ptr(int *start, int *end) {
    //On crée une variable tmp qui va nous permettre de nous faire l'échange
    int tmp;
    // Pour chaque n allant de end - 1 inclus à start exclus
    for (int *n = end - 1; n > start; n--) {
        // Pour chaque i allant de start inclus à n exclus
        for (int *i = start; i < n; i++) {
            // Si t[i] > t[i + 1], échanger les contenus de positions i et i + 1.
            if (*i > *(i + 1)) {
                tmp = *i;
                *i = *(i + 1);
                *(i + 1) = tmp;
            }
        }
    }
}


int main() {
    int tableau[] = {2, 4, 6, 8, 10, 2, 14, 6, 3, 6};
#define TAILLE sizeof(tableau) / sizeof(int)
    int debut = 0;

    // Pour afficher le contenu du tableau avant le changement
    printf("Debut: ");
    for (int z = debut; z < TAILLE; z++) {
        printf("%i ", tableau[z]);
    }
    printf("\n");

    sort(tableau, debut, TAILLE);

    printf("Fin: ");
    for (int k = debut; k < TAILLE; k++) {
        printf("%i ", tableau[k]);
    }
    printf("\n\n");


    int tab[] = {2, 4, 6, 8, 10, 2, 14, 6, 3, 6};
    int *start = &tab[2];
    int *end  = &tab[TAILLE];

    printf("Debut: ");
    for (int *p = start; p < end; p++) {
        printf("%i ", *p);
    }
    printf("\n");
    sort_ptr(start,end);

    printf("Fin: ");
    for (int *p = start; p < end; p++) {
        printf("%i ", *p);
    }
    printf("\n");

}
