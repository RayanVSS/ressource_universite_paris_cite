//
// Created by Alexis on 16/02/2024.
//

#include <iostream>
#include <string.h>
#include <stdlib.h>

enum etat {
    VALIDEE, ENCOURS, EXPEDIEE
};
typedef enum etat etat;
struct commande {
    int num_com;
    int prix_exp;
    int prix_prod;
    etat etat_com;
};
typedef struct commande commande;


void affiche_com(commande c){
    //Je crée une variable de type char qui va stocker la chaine de caractere a renvoyer a la place de l'etat
    char renvoie[10];

    //En fonction de l'etat de la commande j'applique une chaine le char renvoie
    switch (c.etat_com) {
        case VALIDEE :
            strcpy(renvoie, "VALIDEE");
            break;

        case ENCOURS :
            strcpy(renvoie, "ENCOURS");
            break;

        case EXPEDIEE :
            strcpy(renvoie, "EXPERIEE");
            break;
    }

    //J'affiche la commande
    printf("Votre numero de commande est : %i ,"
           "Le prix de l'expedition est de : %i, "
           "Le prix du produit est de : %i,"
           " L'etat du produit est : %s\n"
           ,c.num_com,c.prix_exp,c.prix_prod,renvoie);
}

commande com_alea(int num){
    //On va utiliser la bibliotheque stdlib.h

    int nombreAleatoirePrixExpedition;
    int nombreAleatoireProduit;
    int nombreAleatoireEtatProduit;

    // Génération d'un nombre aléatoire dans l'intervalle demandé dans l'enoncé

        //comme rand() genere un nombre aleatoire entre 0 et RAND_MAX, donc on fait le rand()%(borneSuperieur - borneInferieur + 1)

    nombreAleatoirePrixExpedition = rand() %(20 - 1 + 1);
    nombreAleatoireProduit = rand() %(2000 - 1 + 1) ;
    nombreAleatoireEtatProduit = rand() %(2 - 0 +1) ;

    //On affecter a un etat la valeur qu'on a obtenue
    etat etatProduit;

    switch (nombreAleatoireEtatProduit) {
        case 0:
            etatProduit = VALIDEE;
            break;
        case 1:
            etatProduit = ENCOURS;
            break;
        case 2:
            etatProduit = EXPEDIEE;
            break;
        default:
            printf("Erreur\n");
    }

    struct commande renvoie = {num,nombreAleatoirePrixExpedition,nombreAleatoireProduit,etatProduit};

    return renvoie;
}

void affiche_exp(commande t[], size_t taille){
    //Ca explore toute la liste de commande et appelle la fonction affiche_com si l'etat est expediée
    for(int i = 0; i< taille; i++){
        if(t[i].etat_com == EXPEDIEE){
            affiche_com(t[i]);
        }
    }
}

int nbr_en_cours(commande t[], size_t taille){
    //On stock dans la variable le nombre de commande avec l'etat preparation
    int nombre = 0;

    //On fait une bouble qui explore toute la liste de commande et on rajoute 1 a chaque fois qu'on croise une commande avec l'etat preparation
    for(int i = 0; i< taille; i++){
        if(t[i].etat_com == ENCOURS){
            nombre++;
        }
    }
    return nombre;
}

int cout_validees(commande t[],size_t taille){
    int cout =0;
    //On fait une bouble qui explore toute la liste de commande et on rajoute 1 a chaque fois qu'on croise une commande avec l'etat validee et on rajoute a notre variable son cout
    for(int i = 0; i< taille; i++){
        if(t[i].etat_com == VALIDEE){
            cout = cout + t[i].prix_exp ;
        }
    }
    return cout;
}

void expedie_tout(commande tab[], size_t n){
    //On va explorer tout le tableau tab et on va remplacer tous les etats par expediee
    for(int i = 0; i< n; i++) {
        tab[i].etat_com = EXPEDIEE;
    }

}

/*
int main() {

    // Initialisation du générateur de nombres aléatoires avec le temps actuel
    srand(time(NULL));

    struct commande commande1;
    commande1.num_com = 123;
    commande1.prix_prod = 55;
    commande1.prix_prod = 60;
    commande1.etat_com = VALIDEE;

    struct commande commande2 = {231,121,126,ENCOURS};

    printf("COM_TEST");

    affiche_com(commande1);
    affiche_com(commande2);

    printf("\n\n\nCOM_ALEA_TEST\n");
    affiche_com(com_alea(10));

    printf("\n\n\nTABLEAU_COMMANDE\n");

    #define NBC 10

    struct commande tableauCommande[NBC];

    for (int i = 0; i < NBC; i++) {
        tableauCommande[i] = com_alea(i);
    }

    for (int i = 0; i < NBC; i++) {
        affiche_com(tableauCommande[i]);
    }
    printf("\n\n\nAFFICHE_EXP\n");
    affiche_exp(tableauCommande,NBC);

    printf("\n\n\nNBR_EN_COURS\n");
    printf("%i",nbr_en_cours(tableauCommande,NBC));

    printf("\n\n\nCOUT_VALIDEES\n");
    printf("%i", cout_validees(tableauCommande,NBC));

    printf("\n\n\nEXPEDIE_TOUT\n");
    expedie_tout(tableauCommande,NBC);

    for (int i = 0; i < NBC; i++) {
        affiche_com(tableauCommande[i]);
    }

    /Du coup je pense que oui cela est possible, comme montré ci dessus


}
*/