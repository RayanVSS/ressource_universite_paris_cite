#include <stdio.h>
#include <stdlib.h>
#include <math.h>

unsigned exercice2_1(unsigned a){
    int renvoie = 0;
    for (int compteur = 1 ;compteur <= a ;compteur++) {
        renvoie += pow(compteur,3);
    }
    return renvoie;
}

unsigned fact (unsigned n){
    int renvoie = 1;
    for(int compteur = 1; compteur <= n; compteur ++){
        renvoie *= compteur;
    }
    return renvoie;
}

void fact2 (unsigned n){
    int renvoie = 1;

    for(int compteur = 1; compteur <= n; compteur ++){
        renvoie *= compteur;
        printf("%u! = %u\n",compteur, renvoie);
    }
}

void exercice2_4 (){
    double nombreTotal = 0;
    double nombre;
    double moyenne = 0;
    bool arret = true;
    while(arret){
        printf("Entrez un entier : ");
        scanf("%lf",&nombre);
        if(nombre == 0){
            arret = false;
        }else{
            nombreTotal ++;
            moyenne += nombre;
        }
    }
    printf("La moyenne vaut : %lf",moyenne/nombreTotal);


}
void syracuse(int n){

    int nombre = 0;
    while(n != 1){
        printf("%d ",n);

        if(n%2 == 0){
            n /=2;
        }else{
            n = n*3 +1;
        }

        nombre ++;
    }
    printf("%d ",nombre);


}

#define NOMBRE 27

void syracuseVol(int n){

    int nombre = 0;
    while(n != 1){

        if(n%2 == 0){
            n /=2;
        }else{
            n = n*3 +1;
        }

        nombre ++;
    }
    printf("%d : %d\n",NOMBRE,nombre);


}


void syracuseDefine(){

    //syracus(NOMBRE);
    syracuseVol(NOMBRE);
}

void syracuseTemp(int n,int afficheNombre){

    int nombre = 0;
    while(n != 1){

        if(n%2 == 0){
            n /=2;
        }else{
            n = n*3 +1;
        }

        nombre ++;
    }
    printf("%d : %d\n",afficheNombre,nombre);


}
void syracusBoucle(){

    for(int compteur = 1; compteur < NOMBRE; compteur ++){
        syracuseTemp(compteur,compteur);
    }
}

unsigned retourne(unsigned n){
    unsigned compteur = 1;
    while(!(n/10 == 0)){
        compteur ++;
        n = n/10;
    }
    return compteur;
}

unsigned sommeChiffre(unsigned n) {
    unsigned somme = 0;
    unsigned temp = n;

    while (temp > 0) {
        unsigned dernierChiffre = temp % 10;
        somme += dernierChiffre;
        temp /= 10;
    }

    return somme;
}



bool estNarcissique(unsigned n){
    unsigned somme = 0;
    unsigned temp = n;

    while (temp > 0) {
        // Extraire le dernier chiffre
        unsigned dernierChiffre = temp % 10;
        // Ajouter le chiffre à la somme
        somme += pow(dernierChiffre,3);
        // Passer au chiffre suivant
        temp /= 10;
    }
    return somme == n;

}

void afficheNarcissique(unsigned n){

    for(int compteur = 0;compteur <= n; compteur++ ){
        if(estNarcissique(compteur)){
            printf("%d\n",compteur);
        }
    }
}

unsigned retourneNombre(unsigned n){
    unsigned somme = 0;
    unsigned temp = n;
    int puissance = retourne(n)-1;

    while (temp > 0) {
        unsigned dernierChiffre = temp % 10;
        somme += dernierChiffre * pow(10,puissance);
        puissance -- ;

        temp /= 10;
    }

    return somme;

}

int main () {


    //Exercice 1
    int a,b;
    printf("Bonjour");
    scanf("%d", &a);
    scanf("%d", &b);
    printf("%d + %d  %d\n", a, b, a + b);

    //Exercice 2
    //1
    printf("%u\n",exercice2_1(5));


    //2
    unsigned entier = 0;
    scanf("%u",&entier);
    printf("%u\n",fact(entier));

    //3
    scanf("%u",&entier);
    fact2(entier);

    //4
    exercice2_4();

    //Exercice 3

    syracuse(3);

    syracuseDefine();

    syracuseVol(NOMBRE);

    syracusBoucle();

    //Exercice 4
    //1

    printf("%u",retourne(10));

     //2
     printf("%u",sommeChiffre(100));

     //3
     //a
     printf("%u",estNarcissique(153));

     //b
     afficheNarcissique(1000);

    //4
    printf("%u",retourneNombre(4231111));


    return EXIT_SUCCESS;
}



/*
 * affichage avec
 *
 *%d decimal, unsigned %u decimale non signé, %x(decimale signé), %f float, %lf double
 *
 *printf("%d / %lf = %lf\n", n, x, n / x);
 *
 * ou puts(""); pour les String
 *
 * pour demander quelque chose dans le terminal on demande
 * scanf ("%u", &v);
 *
 * #define NOM contenu
 * c'est comme une variable "static"

 *
 */