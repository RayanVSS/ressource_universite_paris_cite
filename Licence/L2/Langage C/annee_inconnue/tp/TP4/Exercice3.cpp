//
// Created by Alexis on 24/02/2024.
//
#include <iostream>

size_t nbr_occ (int *t, size_t nbr, int v){
    //On crée une variable nbrOcc qui stock le nombre d'occurence de v dans t
    int nbrOcc = 0;

    //On parcout la liste t et a chaque fois qu'on croise une occurence on ajoute 1 a nbrOccurence
    for(int i = 0; i < nbr ; i++){
        if(t[i] == v){
            nbrOcc++;

        }

    }
    return nbrOcc;

}


void nbr_occ_op (int *t, size_t nbr, int v, size_t *pnv){
    printf("Debut : %i ",pnv);

    //On parcout la liste t et a chaque fois qu'on croise une occurence on ajoute 1 a pnv
    for(int i = 0; i < nbr ; i++){
        if(t[i] == v){
            *(pnv)++;

        }

    }
    printf("Fin :%i\n",pnv);
}

void min_max_op (int *t, size_t nbr, int *pmin, int *pmax){
    //On initialise pmin et pmax a la premiere adresse de la liste
    pmin = &t[0];
    pmax = &t[0];
    printf("%i\n",&t[0]);

    //On parcourt la liste et on compare chaque élément de la liste avec pmin et pmax
    for(int i = 1; i < nbr ; i++){
        printf("%i\n",&t[i]);
        //Si c'est plus petit que pmin alors ca devient pmin
        if(pmin > &t[i]){
            pmin = &t[i];
        }
        //Si c'est plus grand que pmax alors ca devient pmax
        if(pmax < &t[i]){
            pmax = &t[i];
        }


        }

    printf("Min : %i , Max : %i\n",pmin,pmax);


}

/*
int main(){
     printf("Exercice 3\n");

    int tableau[] = {2, 4, 6, 8, 10, 2, 14,6,3,6};
    #define TAILLE sizeof(tableau) / sizeof(int)

    printf("%i\n", nbr_occ(tableau,TAILLE,6));

    size_t p = 0 ;
    nbr_occ_op(tableau,TAILLE,6,&p);

    int pmin;
    int pmax;
    min_max_op(tableau,TAILLE,&pmin,&pmax);


}
*/