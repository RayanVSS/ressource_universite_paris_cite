//
// Created by Alexis on 08/02/2024.
//

#include <iostream>


void somme(int T[],int S[], size_t n){
    int tmp = 0; // Le tmp permet de stocket l'ajout des éléments de T pour par la suite l'implémenter dasn S

    for(int compteur = 0; compteur < n; compteur++){ //Premiere boucle qui fait tous les chiffres jusqu'a n
        for(int i = 0; i< compteur; i++){ //Deuxieme boucle qui permet de faire la somme des élements de T
            tmp += T[i]; //On met dans tmp la somme des élements de 0 a i pour remplacer les élements du tableau S par la suite
        }
        S[compteur] = tmp; //On remplace les élements de S( a la position compteuer car T et S font la meme taille)
        tmp = 0; // On remet a 0 pour la prochaine boucle
        printf("%i ", S[compteur]);// On affiche le contenu de S
    }
    printf("\n");
}


void permute(int T[], size_t n){
    int tmp[n]; //On crée un nouveau tableau tmp qui va stocker le tableau T décallé
    tmp[0] = T[n-1]; //On met comme premier élement de tmp le dernier élément de T

    for(int compteur = 1; compteur < n; compteur ++){ // On fait une boucle qui parcours du deuxieme élement au dernier de tmp jusau'au dernier
        tmp[compteur] = T[compteur - 1]; //On ajoute l'élement compteur-1 de T dans tmp
    }
    T = tmp; //On dit que T est égal a tmp

    for(int i = 0; i< n;i++){ //Pour l'affichage du contenu de T
        printf("%i ", T[i]);

    }
    printf("\n");

}

/*
int main() {

    printf("%s\n", "Exercice 1");
    int T[4];
    T[0] = 1;
    T[1] = 2;
    T[2] = 3;
    T[3] = 4;

    int S[4];

    int T2[6];
    T2[0] = 1;
    T2[1] = 2;
    T2[2] = 3;
    T2[3] = 4;
    T2[4] = 5;
    T2[5] = 6;

    int S2[6];

    int nT1 = sizeof(T)/sizeof(int);
    int nS1 = sizeof(S)/sizeof(int);
    int nT2= sizeof(T2)/sizeof(int);
    int nS2 = sizeof(S2)/sizeof(int);


    somme(T,S, nS1);
    somme(T2,S2,nS2);

    T[0] = 1;
    T[1] = 2;
    T[2] = 3;

    T2[0] = 1;
    T2[1] = 2;
    T2[2] = 3;
    T2[3] = 4;
    T2[4] = 5;

    permute(T,nT1);
    permute(T2,nT2);



    return 0;
}
*/


