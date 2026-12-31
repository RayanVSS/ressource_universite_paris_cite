//
// Created by Alexis on 24/02/2024.
//
#include <iostream>

size_t occ (int *t, size_t nbr, int v){

    for(int i = 1; i< nbr; i++){
        if(t[i] == v){
            return i;
        }
    }

    return nbr;

}

int *occ_ptr (int *t, size_t nbr, int v){

    //On stock dans la variable positionRec la position de la premiere occurence
    size_t positionRec = occ(t,nbr,v);

    //Si la taille du tableau est égal a positionRec alors il n'y a pas d'occurence de v dans le tableau
    if(positionRec == nbr){
        return NULL;
    }
    else{
        //Sinon on renvoit l'adresse a la positionRec de t
        return &t[positionRec];
    }
}
/*
int main(){
    printf("Exercice 2\n");

    int tableau[] = {2, 4, 6, 8, 10, 12, 14};
    size_t taille = sizeof(tableau) / sizeof(int);

    printf("%i\n",occ(tableau, taille, 8));
    printf("%i\n",occ_ptr(tableau, taille, 10));

}
 */