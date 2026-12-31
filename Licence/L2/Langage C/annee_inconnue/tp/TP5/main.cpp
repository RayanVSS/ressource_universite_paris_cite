#include <stdio.h>
#include <stdlib.h>
#include <stddef.h>
#include <assert.h>
/*

 Exercice 1

 1/ a)
Pour les 3 bouts de code crées un tableau d'entier t avec les éléments 1,2,3

int t[] = {1,2,3}
int *pt=t;

 Le premier bout de cpde créé un entier pt qui pointe vers le premier élément de pt, la 1
    (Il manque un ';' a la premiere ligne apres avoir créé le tableau t)


    b)

int t[3] = {1,2,3};
int *pt = &t[0];

Le deuxieme bout de code crée un entier pt qui prends la valeur du premier élément de t, la 1

    c)

int t[3] = {1,2,3};
int *pt = t + 1;

 Le troisieme bout de code créé un entier pt qui pointe vers l'élément de t[1] (t[0 +1])
 donc pt = 2


    d)

int t[3] = {1,2,3};
int *pt = &t[1];

 Le quatrieme bout de code créé un entier pt qui prends la valeur a la position 1 de t la c'est 5



 2/

int t[] = {1, 5, 3};
int *pt;
t = pt;

 Cela renvoit une erreur car *pt est un int et t est un tableau donc le tableau t ne peut pas etre egal a pt.

 3/
    a)

int t[3];
int *pt = malloc (5 * sizeof (int));
pt = t;

 On crée un tableau static t et on l'aloue e un pointeur pt, il y a une erreur de typage car c'est incompatible


    b)

int t[5] = malloc (5 * sizeof (int));
    
On crée de l'espace memoire grace a malloc de de taille 5


4/
    a)

int *pt = malloc (5*sizeof(int));
*pt = 10;
*(pt + 1) = 20;
*(pt + 12) = 30;

On aloue de l'espoire memoire pour faire un tableau pt de taille 5
 puis on d'accéder à des emplacements mémoire spécifiques pour assigner des valeurs
 cela renvoit une erreur car la 13eme position du tableau n'existe pas


    b)

int *pt = malloc(5 * sizeof (int));
pt[0] = 10;
pt[1] = 20;
pt[12] = 30;

On crée un tableau pt de taille 5 en alouant de la place memoire et on attribut 10 au premier element du tableaun ensuite 20 au 2eme
 puis on a une erreur car le tableau n'est que de taille 5 et on essaye d'attribuer 30 a la position 12 du tableau




 */


struct array {
    int *content;
    size_t capacity;
    size_t size;
};
typedef struct array array;




array *array_init(size_t capacity) {

    //Je crée un nouvel array "liste" en alouant de l'espace memoire, j'initialise sa capacite a capacity et sa taille a 0
    array *liste = (array *)malloc(sizeof(array));
    liste->capacity = capacity;
    liste->size = 0;
    //J'aloue un nouvel espare memoire qui est de la taille de la capacite, je cast a int* car l'IDE me renvoit une erreur autrement
    liste->content = (int*)malloc(capacity * sizeof(int));

    //Je verifie qu'il y a bien de l'espace memoire, sinon je renvoie une erreur
    if(liste ->content == NULL){
        perror("Probleme allocation");
        exit(1);
    }

    return liste;


}

void array_destroy(array *pa){

    //On verifie que c'est pas null (Je pense que sans la verification ca marche quand meme, comme la fonction free ne fait rien si c'est null)
    if (pa != NULL) {
        //On libere de la place memoire du contenu de pa
        free(pa->content);

        //On libere l'espace memoire de pa, car vient de vider son contenu juste avant, donc ne sert plus
        free(pa);
    }

}

int array_get(array *pa, size_t index) {
    assert(index < pa->size); // Vérification que l'index est inférieur à la taille du tableau
    return pa->content[index];
}


void array_set(array *pa, size_t index, int value) {
    assert(index < pa->size); // Vérification que l'index est inférieur à la taille du tableau
    pa->content[index] = value;
}


bool array_append(array *pa, int value){

    //On regard eis la taille du tableau est plus grand ou egal a la capacité aloué, si oui alors on renvoit false
    if(pa ->size >= pa ->capacity){
        return false;
    } else{
        //Sinon on rajoute 1 a size et on rajoute le nouvel élément a la position size -1

        pa -> size++;
        pa -> content[ pa ->size -1] = value;
        return true;
    }

}

void array_print(array *pa){

    printf("[ ");

    //On parcourt toute la liste en affichant le contenue de pa
    for(int i = 0; i < pa->capacity; i++){
        printf("%i ", pa ->content[i]);
    }
    printf("]\n");

}

int *array_search(array *pa, int value){

    //On fait une bouble qui parcourt la contenu de pa
    for(int i = 0; i < pa->capacity; i++){

        //Si on trouve la premiere occurence alors on renvoit son adresse
        if(pa ->content[i] == value){
            return &pa ->content[i];
        }
    }

    //Si on arrive a la c'est qu'on a parcouru toute la liste et on a pas trouvé d'occurence donc on renvoit NULL
    return NULL;


}

array *array_init_from(int *data, size_t length, size_t capacity){
    assert(capacity >= length); // Vérification que capacity est supérieur ou égal à length
    array *liste = array_init(capacity); //On crée un nouveau array de longueur capacity

    //A l'aide d'une boucle on rajoute dans liste les éléments de data
    for (size_t i = 0; i < length; i++) {
        liste->content[i] = data[i];
        liste->size++;
    }
    return liste;
}

void array_remove(array *pa, size_t index) {
    assert(index < pa->size); //On vereifie que c'est bien que l'index est dans pa

    //On fait une boucle de l'index jusqu'au dernier element de pa
    for (size_t i = index; i < pa->size - 1; i++) {

        //On fait le décalage vers la gauche de chaque élément
        pa->content[i] = pa->content[i + 1];
    }
    //Comme on a supprimé l'élément a la position index de pa alors on décrémente size
    pa->size--;
}

void array_insert(array *pa, size_t index, int value) {
    assert(index <= pa->size); //On verifie que l'index est bien dans pa

    //On verifie qu'on a de la place ou non dans le array en comaparant size et capacity

    //Si size est est plus grand ou egal a capacity alors il y a plus de place donc on aggrandit la taille de la memoire alloué
    if (pa->size >= pa->capacity) {
        pa->capacity = pa ->capacity + 1; //Je demande de rajouter une place dans le tableau (on peut rajouter autant qu'on veut)
        pa->content = static_cast<int *>(realloc(pa->content, pa->capacity * sizeof(int))); //On réalloue la place memoire
        if (pa->content == NULL) { //On verifie que ca a bien etait fait, si c'est égal a null alors on renvoit une erreur
            perror("Problème de réallocation de mémoire");
            exit(1);
        }
    }
    //On fait une boucle dans le sens inverse, qui va décrémenter de la taille du tableau jusqu'a l'index (on parcourt de droite a gauche le tableau)
    for (size_t i = pa->size; i > index; i--) {
        //On décalle tous les éléments jusau'a l'index par la droite
        pa->content[i] = pa->content[i - 1];
    }
    //On rajoute la valeur d l'index et on fait +1 a la taille des éléments présents dans le tableau
    pa->content[index] = value;
    pa->size++;
}


int main() {

    printf("Exercice 2\n");

    array *myArray = array_init(5);
    assert(myArray != NULL);


    assert(array_append(myArray, 40));
    assert(array_append(myArray, 50));
    assert(array_append(myArray, 30));

    printf("Array : ");
    array_print(myArray);

    array_set(myArray, 0, 10);
    array_set(myArray, 1, 20);

    assert(array_append(myArray, 40));
    assert(array_append(myArray, 50));

    printf("Array : ");
    array_print(myArray);

    printf("Position 4 : %d",array_get(myArray,3));

    int *result = array_search(myArray, 20);
    assert(*result == 20);

    int data[] = {1, 2, 3};
    size_t length = sizeof(data) / sizeof(data[0]);
    array *newArray = array_init_from(data, length, 5);
    assert(array_get(newArray, 0) == 1);
    assert(array_get(newArray, 1) == 2);
    assert(array_get(newArray, 2) == 3);

    array_remove(myArray, 1);
    assert(array_get(myArray, 1) == 30);

    array_insert(myArray, 1, 25);
    assert(array_get(myArray, 1) == 25);


    array_destroy(myArray);
    array_destroy(newArray);
}
