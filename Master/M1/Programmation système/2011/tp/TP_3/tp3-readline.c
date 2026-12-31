#include <string.h>
#include <stdlib.h>
#include <stdio.h>
#include <readline/readline.h>
#include <readline/history.h>

/* To compile:
 * gcc -Wall -g -l readline -o minishell tp3.c */

char **parse(char *s, char c)
{
    char **r, *sc = strdup(s);
    char delim[2] = { c, 0 };
    int n = 1, j, i = 0;
    for(j = 0; sc[j]; j++)
            if((sc[j] != c) && (j == 0 || sc[j-1] == c)) n++;
    r = malloc(n * sizeof(char *));
    r[i] = strtok(sc, delim);
    while ((r[++i] = strtok(0, delim)));
    return r;
}

void execute(char **cmd) {
    /* Question 1 */

    return;
}

int main(int argc, char **argv)
{
    char *cmd, **cmd_split;
    
    while(1) {
        if((cmd = readline("> ")) == NULL) break;
        cmd_split = parse(cmd, ' ');
        execute(cmd_split);
        free(cmd);
        free(*cmd_split); free(cmd_split);
    }

    return 0;
}
