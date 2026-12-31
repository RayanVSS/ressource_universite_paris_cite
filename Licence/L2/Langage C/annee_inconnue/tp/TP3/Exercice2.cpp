//
// Created by Alexis on 16/02/2024.
//

#include <iostream>
#include <math.h>

#define N 100

struct polynome{
    int de;
    int co[N];
};
typedef polynome polynome;

int eval(polynome p, int entier){

    //On initialise valeurTotal qu'on renvoie a la fin avec le premier element de la liste car il n'y a pas de calcule a faire dessus
    int valeurTotal = p.co[0];

    //On parcours tous les éléments de 1 a de + 1
    for(int i = 1; i< p.de+1; i++){

        //On rajoute a valeur total
        valeurTotal = valeurTotal + (p.co[i] * pow(entier,i));
    }
    return valeurTotal;

}

void print_poly(polynome p){


    //D'abord on va afficher le premier element (qui n'est jamais egal a 0), car par la suite il y aura des + et des par la suite
        printf("%iX^%i", p.co[p.de],p.de);


    //On va faire une boucle qui va parcourir du dernier element-1 du tableau jusqu'au premier
    for(int i = p.de -1; i > 0; i--){

        //On va regarder si l'element est different de 0 si oui on l'affiche
        if(p.co[i] != 0){

            //On verifie qu'il est positif, si oui on affiche + devant le nombre
            if(p.co[i] >0){

                //On verifie que la puissance est different de 1, si oui alors on affiche la puissance
                if(i != 1){
                    printf("+%iX^%i", p.co[i],i);

                }else{ //Sinon on affiche pas la puissance
                    printf("+%iX", p.co[i]);

                }

            }else{//Sinon on affiche directelent le -

                //On verifie que la puissance est different de 1, si oui alors on affiche la puissance
                if(i != 1){
                    printf("%iX^%i", p.co[i],i);

                }else {//Sinon on affiche pas la puissance
                    printf("%iX", p.co[i]);
                }
            }

        }

    }
    //On affiche le premier element de la liste si il est different de 0, il est a part car il n'a pas de X
    if(p.co[0] != 0) {

        //On verifie qu'il est positif, si oui on affiche + devant le nombre
        if (p.co[0] > 0) {
            printf("+%i", p.co[0]);

        } else { //Sinon on affiche directement avec la negation
            printf("%i", p.co[0]);

        }
    }
    printf("\n");

}

polynome derive(polynome p){
    //On initialise une variable de type polynome qui sera le polynome derive donne en parametre
    struct polynome polynomeDerive;
    //Comme on derive, la puissance la plus haute descend de 1 et il n'y a plus la constante du polynome d'origine
    polynomeDerive.de = p.de -1;

    //On fait une bouble qui parcourt de l'element le plus haut du polynome jusqu'a avant la constante
    for(int i = p.de; i>0;i--){

        //On decale de 1 puis on ajoute dans le polynome derive la multiplication de la puissance avec la constante du polynome d'origine
            //On peut dire qu'on derive ici
        polynomeDerive.co[i-1] = p.co[i]*i;
    }

    return polynomeDerive;
}

polynome sommePolynome(polynome p1, polynome p2){
    //On crée une varible de type polynome qui sera la somme des 2 polynomes en parametre
    struct polynome renvoie;

    //On applique a renvoie le de le plus haut entre les 2 polynomes en parametre
    if(p1.de > p2.de){
        renvoie.de = p1.de;
    }else{
        renvoie.de = p2.de;
    }



    if(p1.de > p2.de){ //On compare p1 et p2 car par la suite on va rajouter tous les éléments du plus grand , la on rajoute p1
        //On rajoute la somme de p1 et p2 dans renvoie jusqu"a ce qu'il n'y a plus d'element dans p2
        for(int i = 0; i< p2.de + 1 ;i++){
            renvoie.co[i] = p1.co[i] + p2.co[i];
        }
        //Ensuite on rajoute tous les elements au dessus du degré de p2

        for(int y = p2.de+1; y< p1.de + 1 ;y++){
            renvoie.co[y] = p1.co[y];

        }
    }else{//Ici on rajoute p2 ou on arrete
        //On rajoute la somme de p1 et p2 dans renvoie jusqu"a ce qu'il n'y a plus d'element dans p1

        for(int i = 0; i< p1.de + 1 ;i++){
            renvoie.co[i] = p1.co[i] + p2.co[i];
        }
        if(p1.de == p2.de){//On regarde si il p1 et p2 on le meme degré, si oui alors on renvoit
            return renvoie;
        }else{ //sinon on continue de rajouter les elements de p2
            //Ensuite on rajoute tous les elements au dessus du degré de p1
            for(int y = p1.de+1; y< p2.de + 1 ;y++) {
                renvoie.co[y] = p2.co[y];
            }
        }


    }


    return renvoie;
}


polynome multiplicationPolynome(polynome p1, polynome p2){

    //On crée une variable qui va stocker la multiplication des 2 polynomes en parametre
    struct polynome renvoie {renvoie.de = p1.de + p2.de};

    //On fait une double boucle pour parcourir tous les elements de p1 * le nombre d'element dans p2
    for(int i = 0; i<p1.de +1; i++){
        for(int y = 0; y< p2.de +1; y++){

            //On fait la somme de la p2.co[y] et p1.co[i] qu'on ajoute aux elements de renvoir[x,y]
            renvoie.co[i+y] =renvoie.co[i+y] + p2.co[y] * p1.co[i];

        }
    }

    return renvoie;

}


/*
int main(){
    struct polynome test;
    test.de = 3;
    test.co[0] = 1;
    test.co[1] = 4;
    test.co[3] = 3;


    printf("%i\n",eval(test,-1));

    print_poly(test);
    print_poly(derive(test));

    struct polynome p1;

    p1.de = 2;
    p1.co[0] = 1;
    p1.co[1] = 1;
    p1.co[2] = 2;

    struct polynome p2;

    p2.de = 1;
    p2.co[0] = 2;
    p2.co[1] = 3;


    print_poly(sommePolynome(p1,p2));

    print_poly(multiplicationPolynome(p1,p2));


}
 */