//
// Created by Alexis on 25/03/2024.
//

#include <stdlib.h>
#include <stdio.h>
#include <assert.h>

struct maillon{
    int coef;
    int degre;
    struct maillon *suiv;
};
typedef struct maillon maillon;


maillon *creer_monome(int c, int d){
    maillon *res = malloc(sizeof(maillon));
    assert(res != NULL);
    res->coef = c;
    res->degre = d;
    res->suiv = NULL;
    return res;
}

void liberer(maillon *p){
    maillon *temp;

    while (p != NULL)
    {
        temp = p;
        p = p->suiv;
        free(temp);
    }
}



double pow(double base, int puissance){
    double res = 1;

    for (int i = 0; i < puissance; i++){
        res = res * base;
    }

    return res;
}


double evaluer_polynome(maillon *p, double x){
    double res = 0;
    maillon *pt = p;

    while (pt != NULL){
        res += pt->coef * pow(x, pt->degre);
        pt = pt->suiv;
    }

    return res;
}


void afficher_polynome(maillon *p){
    printf("\n");
    while (p != NULL){
        printf("%dX^%d ", p->coef, p->degre);
        p = p->suiv;
    }
    printf("\n");
}

maillon *ajouter_monome(maillon *p , int c, int d){
    maillon *pt = p;

    if (pt == NULL){
        pt = creer_monome(c, d);
        return pt;
    }

    if(pt->degre < d){
        maillon *res = creer_monome(c, d);
        res->suiv = p;
        return res;
    }

    maillon *temp = pt;

    while (temp->suiv != NULL){
        if (temp->degre == d){
            // Si le degre est egal donc on l'ajoute directement
            temp->coef += c;
            return pt;
        }
        else if ((temp->suiv)->degre < d){
            // Enfin si le degre suivant est plus petit que le degre a ajouter,
            // donc il est entre eux, il faut produire en un nouveau
            maillon *nouvelle_monome = creer_monome(c, d);

            nouvelle_monome->suiv = temp->suiv;

            temp->suiv = nouvelle_monome;
            return pt;
        }
        temp = temp->suiv;
    }



    // pt->suiv == NULL
    if (pt->degre == d){
        temp->coef += c;
    }
    else{
        // Si le degre est le plus petit, alors on fait en un nouveau
        // et ajoute a la fin de la liste chainee
        temp->suiv = creer_monome(c, d);
    }

    return p;
}




maillon *copie(maillon *p){
    if (p == NULL){
        return NULL;
    }


    maillon *res = creer_monome(p->coef, p->degre);
    maillon *current;
    maillon *prev = res;
    for(maillon *temp = p->suiv; temp != NULL; temp = temp->suiv){
        current = creer_monome(temp->coef, temp->degre);
        prev->suiv = current;
        prev = prev->suiv;
    }

    return res;
}

maillon *somme(maillon *p1, maillon *p2){
    maillon *res = NULL;

    for (maillon *temp = p1; temp != NULL; temp = temp->suiv){
        res = ajouter_monome(res, temp->coef, temp->degre);
    }

    for (maillon *temp = p2; temp != NULL; temp = temp->suiv){
        res = ajouter_monome(res, temp->coef, temp->degre);
    }

    return res;
}





int main(){
    maillon *p1 = creer_monome(3, 5);
    p1 = ajouter_monome(p1, 2, 2);
    p1 = ajouter_monome(p1, 1, 0);
    p1 = ajouter_monome(p1, 7, 7);
    printf("p1:");
    afficher_polynome(p1);

    maillon *p2 = creer_monome(1, 1);
    p2 = ajouter_monome(p2, 2, 2);
    p2 = ajouter_monome(p2, 3, 3);
    p2 = ajouter_monome(p2, 4, 4);
    p2 = ajouter_monome(p2, 5, 5);
    printf("p2:");
    afficher_polynome(p2);

    printf("Somme de p1 et p2: ");
    maillon *temp = somme(p1, p2);
    afficher_polynome(temp);

    printf("Copie de cette somme: ");
    maillon *temp2 = copie(temp);
    afficher_polynome(temp2);

    printf("Evaluer: \n");
    maillon *mtab[3] = {p1, p2, temp};
    char *names[] = {"p1", "p2", "somme"};

    for(int i = 0; i < 3; i++){
        for (int j = 0; j < 4; j++)
        {
            printf("\n%s(%d): %f", names[i], j, evaluer_polynome(mtab[i], j));
        }
    }


    liberer(p1);
    liberer(p2);
    liberer(temp);
    liberer(temp2);
}
