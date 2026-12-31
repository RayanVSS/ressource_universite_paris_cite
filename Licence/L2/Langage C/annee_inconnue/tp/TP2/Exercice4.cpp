//
// Created by Alexis on 12/02/2024.
//

#include <iostream>
#include <assert.h>

struct fraction{ // On fait une structure sous le nom de fraction avec 2 variables de type long int (numérateur et dénominateur)
    long int numérateur;
    long int dénominateur;
};

typedef fraction fraction;


fraction build(long int n, long int d){
    assert(!(d==0)); // si le dénominateur est différent de 0 alors on peut faire une fraction sinon ca retourne une erreur
    struct fraction f = {.numérateur = n, .dénominateur = d};
    return f;
}


bool eq_fraction(fraction f, fraction g){
    return f.numérateur/f.dénominateur == g.numérateur/g.dénominateur; // renvoie directement si les 2 fractions sont egaux
}

bool is_int(fraction f){

    return f.numérateur % f.dénominateur == 0; //On calcule le modulo, si le mudolo est différent de 0 alors ce n'est pas un chiffre entier(sans virgule)

}

fraction sum(fraction f, fraction g){
    fraction tmp; //On créé une variable qui va stocker les calcules du dénominateur et du numerateur

    if(f.dénominateur == g.dénominateur){ //Si ils ont le meme dénominateur on fait le calcul normalement
        tmp.dénominateur = f.dénominateur;
        tmp.numérateur = f.numérateur + g.numérateur;

    }else{// Sinon on multiplie les denominateurs entre eux et l'ajout des numerateur en mulpliant préalablement l'un par le dénominateur de l'autre
        tmp.dénominateur = f.dénominateur * g.dénominateur;
        tmp.numérateur = (f.numérateur * g.dénominateur ) + (g.numérateur * f.dénominateur);

    }
    return tmp;
}


fraction sub(fraction f, fraction g){
    fraction tmp; //On fait pareil que pour la somme sauf que a la place des + on a des -

    if(f.dénominateur == g.dénominateur){
        tmp.dénominateur = f.dénominateur;
        tmp.numérateur = f.numérateur - g.numérateur;

    }else{
        tmp.dénominateur = f.dénominateur * g.dénominateur;
        tmp.numérateur = (f.numérateur * g.dénominateur ) - (g.numérateur * f.dénominateur);

    }
    return tmp;
}

fraction mul(fraction f, fraction g){
    fraction tmp;//On multiplie les numerateurs entre eux et les dénominateurs entre eux également

    tmp.numérateur = f.numérateur * g.numérateur;
    tmp.dénominateur = f.dénominateur * g.dénominateur;

    return tmp;
}

long pgcd(long a, long b){
    //Traduction de l'algorithme
    long x = a;
    long y = b;
    while(y!=0){
        long r = x % y;
        x = y;
        y = r;
    }
    return x;
}

fraction reduce(fraction f){

    long div = pgcd(f.numérateur,f.dénominateur); //On crée une variable div qui sera le pgcd du num et du den de f

    //On divise le numerateur et le denominateur par le pgcd pour que ca soit irréductible
    f.numérateur = f.numérateur/div;
    f.dénominateur = f.dénominateur/div;

    if(f.dénominateur < 0) { //Si le dénominateur est négatif on change les signes du num et du den

        f.numérateur = f.numérateur * -1;
        f.dénominateur = f.dénominateur * -1;


    }
    return f;

}


int main(){
    printf("Exercice 4\n");
    fraction f = build(20,2);
    fraction k = build(10,1);

    printf("Fraction: %li / %li\n", f.numérateur,f.dénominateur );

   //fraction g = build(20,0);

    fraction ex_fractions [] = {
            build(1,1),
            build(1,2),
            build(2,4),
            build(-9,3),
            build(8,-20),
            build(-5,-1),
            build(1,-3)};

    printf("%d\n", eq_fraction(k,f));

    printf("%d\n", is_int(f));

    fraction test = sum(ex_fractions[1],ex_fractions[2]);
    printf("numerateur: %i, dénominateur :%i\n",test.numérateur,test.dénominateur);

    fraction test2 = sub(ex_fractions[3],ex_fractions[4]);
    printf("numerateur: %i, dénominateur :%i\n",test2.numérateur,test2.dénominateur);

    fraction test3 = mul(ex_fractions[5],ex_fractions[6]);
    printf("numerateur: %i, dénominateur :%i\n",test3.numérateur,test3.dénominateur);

    printf("%i\n", pgcd(1121212,1212130));

    fraction test4 = reduce(ex_fractions[4]);
    printf("numerateur: %i, dénominateur :%i\n",test4.numérateur,test4.dénominateur);

    fraction test5 = reduce(ex_fractions[3]);
    printf("numerateur: %i, dénominateur :%i\n",test5.numérateur,test5.dénominateur);


}