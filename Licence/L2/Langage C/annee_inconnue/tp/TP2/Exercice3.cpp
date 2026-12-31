//
// Created by Alexis on 11/02/2024.
//

#include <iostream>


static int g(int n); // On initialise en static les fonctions g et f appelés par la suite
static int f(int i);

static int f(int n){
    // Code traduit de l'algorithme donné pour f
    if(n == 1){
        return 2;
    }else{
        return 2*(g(n-1));
    }

}

static int g(int n) {
    // Code traduit de l'algorithme donné pour g

    if(n == 1){
        return 1;
    }else{
        return 3*(f(n/2));
    }
}

/*
int main(){

    printf("Exercice 3\n");
    printf("%i", f(20));


}
*/