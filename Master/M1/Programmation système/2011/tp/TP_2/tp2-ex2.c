#include <unistd.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>

int main(int argc, char *argv[]) {
    char c[2];
    int f = open(argv[1], O_RDONLY);
    if (fork()) {
        c[0] = 'a';
        while (read(f, c + 1, 1))
            write(STDOUT_FILENO, c, 2);
    }
    else {
        c[0] = 'b';
        while (read(f, c + 1, 1))
            write(STDOUT_FILENO, c, 2);
    }
    close(f);
    return 0;
}

