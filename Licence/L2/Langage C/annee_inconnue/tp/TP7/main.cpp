#include <iostream>
#include <cassert>


int nbr_words(const char *s){
    int nbr = 0;
    bool mot = false;

    //On parcours tous les éléments de s
    while(*s != '\0'){

        //Si on arrive a la fin du mot
        if(*s == ' ' &&  mot == true){
            nbr ++;
            mot = false;
        }

        //Si on arrive a un nouveau mot
        if(*s != ' ' &&  mot == false){
            printf("%c",*s);
            mot = true;
        }
        //On passe au prochain char
        s++;

    }

    //Si a la fin on fini par un char
    if(mot){
        nbr++;
    }

    return nbr;
}



int word_len(const char *w) {
    // On vérifie que ce n'est pas un espace
    assert(*w != ' ');
    int longueur = 0;

    // On va parcourir w jusqu'à tomber sur le prochain espace ou si on arrive à la fin
    while (*w != ' ' && *w != '\0') {
        longueur++;
        w++;
    }

    return longueur;
}



char *extract_word(const char *w, int *pl) {
    // Vérifie que w pointe vers le début d'un mot
    assert(*w != ' ');

    // Calculer la longueur du mot
    int len = 0;
    const char *temp = w;
    while (*temp != ' ' && *temp != '\0') {
        len++;
        temp++;  // Passer au caractère suivant
    }

    // Allouer de la mémoire pour le mot extrait
    char *extracted_word = (char *)malloc((len + 1) * sizeof(char));
    if (extracted_word == NULL) {
        fprintf(stderr, "Allocation mémoire échouée\n");
        exit(EXIT_FAILURE);
    }

    // Copier le mot dans la nouvelle chaîne de caractères
    memmove(extracted_word, w, len);
    extracted_word[len] = '\0'; // Terminer la chaîne avec un caractère nul

    // Stocker la longueur du mot à l'adresse pl
    *pl = len;

    return extracted_word;
}

char *next_word(char *w) {
    // On parcours la liste de w jusqu'a ne plus tomber sur un espace
    while (*w == ' ' || *w == '\0') {
        //Si on arrive a la fin de la chaine alors on renviue NULL
        if (*w == '\0') {
            return NULL;
        }
        w++;
    }
    return w;
}


int main() {
    const char *s = " abc dlzzc oaozkd jbahvdau  djzaohdzu ca dzsn";


    int num_words = nbr_words(s);
    printf("Le nombre de mots dans la chaîne est : %d\n", num_words);

    const char *a = s+28;
    printf("Longueur du mot: %d\n", word_len(a));

    const char *w = s+28;
    int len;
    char *extracted = extract_word(w, &len);

    printf("Mot extrait : %s\n", extracted);
    printf("Longueur du mot : %d\n", len);

    char t[] = "   abc d";
    char i[] = "       ";
    char *k = t;
    char *next = next_word(k);
    if (next != NULL) {
        printf("Prochain mot : %s\n", next);
    } else {
        printf("Aucun mot trouvé après cette adresse.\n");
    }

    k = i;
    next = next_word(k);
    if (next != NULL) {
        printf("Prochain mot : %s\n", next);
    } else {
        printf("Aucun mot trouvé après cette adresse.\n");

    }

}
