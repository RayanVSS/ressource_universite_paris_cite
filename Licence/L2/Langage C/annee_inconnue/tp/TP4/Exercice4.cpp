//
// Created by Alexis on 24/02/2024.
//

#include <iostream>


void print_tab (int *t, size_t start, size_t end){

    //On va faire une boucle qui va parcourir de start a end-1 et on l'affiche
    for(int i = start; i < end-1; i++){
        printf("%p : %i\n",t[i],t[i]);
    }

}

void print_tab (int *pstart, int *pend){
    //On initialise dans le main c'est quoi pstart et pend

    //On va faire une boucle qui va parcourir de pstart a end-1 et on l'affiche
    for(int *i = pstart; i < pend-1; i++){
        printf("%p : %i\n",i,*i);
    }

}

/*

int main(){
    printf("Exercice 4\n");

    int tableau[] = {2, 4, 6, 8, 10, 2, 14,6,3,6};
    #define TAILLE sizeof(tableau) / sizeof(int)
    size_t debut = 3;
    size_t fin = TAILLE;
    print_tab(tableau,debut,fin);

    int *debutTab = &tableau[4];
    int *finTab = &tableau[TAILLE];
    print_tab(debutTab,finTab);
}

*/