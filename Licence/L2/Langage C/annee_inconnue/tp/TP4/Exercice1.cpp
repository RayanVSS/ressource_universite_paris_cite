//
// Created by Alexis on 24/02/2024.
//
#include <iostream>

void swap(int *p, int *q){
    int tmp = *p; //On stock dans tmp la veleur pointé par p
    *p = *q; // On donne la valeur de *q a p
    *q = tmp; // On donne tmp a q, pour que comme ca p obtient la valeur de q et q obtient la valeur de p
}

void swapTab(int *tab, int taille){
    //On affiche d'abord le ontenu pour ensuite comparer
    printf("Avant: ");
    for(int n = 0; n < taille;n++){
        printf("%i ", tab[n]);
    }
    printf("\n");

    int tmp = 0; // On initialise tmp qui sera notre variable de stockage

    //On fait une boucle qui parcourt la moitié des élément de la liste
    for(int i = 0; i< taille/2;i++){
        //On compare l'element i (qui va jusqu'a la moitié de facon croissante) avec l'element sizeof(tab)/sizeof(int)-i-1 qui commence a la fin du tableau et qui va jusqu'a la moitié du tableau(de facon décroissante)
        swap(&(tab[i]),&(tab[taille-i -1]));
    }

    //On affiche le ontenu apres avoir comparé
    printf("Apres: ");
    for(int x = 0; x < taille;x++){
        printf("%i ", tab[x]);
    }
    printf("\n");

}


/*
int main() {
    printf("Exercice 1\n");

    int x, y;
    x = 5;
    y = 6;
    printf ("(avant) x : %d, y : %d\n", x, y); // => (avant) 5 6
    swap (&x, &y);
    printf ("(apres) x : %d, y : %d\n", x, y); // => (apres) 6 5

    int tab[]{5, 6, 7, 8, 9, 10,11};
    #define TAILLE sizeof(tab)/sizeof(int)
    swapTab(tab, TAILLE);



}
*/
