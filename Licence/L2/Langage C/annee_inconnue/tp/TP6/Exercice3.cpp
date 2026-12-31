//
// Created by Alexis on 06/03/2024.
//

#include <stdio.h>
#include <assert.h>
#include <string.h>

typedef struct{
    size_t indice;
    size_t len;
} mutation;

mutation mutationBuild(size_t indice, size_t len){
    mutation res = {.indice = indice, .len = len};
    return res;
}


void mutationPrint(mutation m){
    printf("\nMutation:\nindice: %zu\nlen: %zu\n", m.indice, m.len);
}


bool sameExist(const char *s, const char *sub, size_t i_generale){
    size_t i_sub = 0;
    char ch = s[i_generale];
    while (ch != '\0')
    {
        if (ch == sub[i_sub])
        {
            i_sub++;
            if (sub[i_sub] == '\0')
            {
                return true;
            }
            ch = s[i_generale + i_sub];
        }
        else
        {
            return false;
        }
    }
    return false;
}


int nboc(const char *s, const char *sub)
{
    size_t i_generale = 0;
    int comp = 0;
    char ch = s[i_generale];
    while (ch != '\0')
    {
        if (sameExist(s, sub, i_generale))
        {
            comp++;
        }
        ch = s[++i_generale];
    }

    return comp;
}


bool sameLength(const char *s, const char *t)
{
    size_t n = 0;
    while(s[n] != '\0' && t[n] != '\0')
    {
        n++;
    }

    if (s[n] != '\0' || t[n] != '\0')
    {
        return false;
    }
    return true;
}


mutation diff(const char *s, const char *t)
{
    assert(sameLength(s, t));
    size_t index = 0;
    size_t longueur = 0;
    size_t indice = 0;
    while (s[index] != '\0' && t[index] != '\0')
    {
        if (s[index] != t[index])
        {
            indice = index;
            while(s[index] != t[index])
            {
                longueur++;
                index++;
            }
            return mutationBuild(indice, longueur);
        }

        index++;
    }
    return mutationBuild(indice, index);
}

mutation longest(const char *s, const char *t)
{
    assert(sameLength(s, t));
    mutation current_mutation = diff(s, t);
    mutation mutation_a_comparer;
    size_t index = current_mutation.indice + current_mutation.len;
    while (s[index] != '\0' && t[index] != '\0')
    {
        if (s[index] != t[index])
        {
            mutation_a_comparer = diff(&s[index], &t[index]);
            if (mutation_a_comparer.len > current_mutation.len)
            {
                current_mutation.len = mutation_a_comparer.len;
                current_mutation.indice = index;
            }
            index += mutation_a_comparer.len;
        }
        else
        {
            index++;
        }
    }
    return current_mutation;
}

char *longest_string(const char *s, const char *t)
{
    mutation longest_mutation = longest(s, t);
    char *res = (char*)malloc((longest_mutation.len + 1) * sizeof(char));
    memmove(res, &s[longest_mutation.indice], longest_mutation.len);
    res[longest_mutation.len] = '\0';


    return res;
}




int main(){

    char *s1 = "helloll";
    char *s2 = "ll";

    printf("%d", nboc(s1, s2));

    char *s3 = "aaccca";
    char *s4 = "aaaaaa";

    mutationPrint(diff(s3, s4));

    char *s5 = "azertyuiopmlkjhh";
    char *s6 = "azefghuiopqsdfgh";

    mutationPrint(longest(s5, s6));

    printf("%s", longest_string(s5, s6));



}
