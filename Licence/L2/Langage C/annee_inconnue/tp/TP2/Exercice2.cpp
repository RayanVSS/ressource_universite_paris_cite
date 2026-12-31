//
// Created by Alexis on 08/02/2024.
//
#include <iostream>
#include <stdbool.h>

#define SUP 50

void initialisation(bool T[],size_t n){

    //On fait une boucle du 2eme élément jusqu'au dernier pour tout initialiset a true
    for(int compteur = 2; compteur < n; compteur ++){

            T[compteur] =  true;
        }

    }

void remplissage(bool T[], size_t n){

    int position; // Permet de savoir quel chiffre on prend et par la suite le faire +i pour ses multipkes

    for(int i = 2; i < n; i++){ // Un boucle qui parcours tous les éléments de i

        position = 2*i; //On multiplie par 2*i pour avoir le premier multiple de l'élement i

        while(position < n){ //On refait une boucle qui regarde si le multiple est bien inférieur a la taille du tableau, donc si il est bien présent
            T[position] = false; //On met a false si il est multiple
            position = position + i; //On regarde pour le prochain multiple en rajoutant i

        }

    }


}

void affichNbPremier(bool T[], size_t n){

    initialisation(T,n); //On initialise le tableau a true
    remplissage(T,n);//On garde que les nombres premier

    for(int compteur = 0; compteur< n; compteur++){ //On fait une boucle qui parcours toute la liste de T

        if(T[compteur]){ //Si c'est true alors on affiche le nombre (i)
            printf("%i ", compteur);
        }

    }
}





/*
int main(){
    /*
    printf("%s\n","Exercice 2");

    bool tabBool[SUP];
    affichNbPremier(tabBool,SUP);

}
*/