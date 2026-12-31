**L3 Informatique -- Programmation efficace**

## Allumer ~~le feu~~ les ampoules

#### Le problème

Vous avez récemment refait toute l'installation électrique de votre
maison, avec un éclairage LED tricolore (rouge, vert, bleu) dans chaque
pièce. Des boutons poussoirs disséminés dans la maison permettent d'en
contrôler la couleur. Chaque bouton est connecté à une ou plusieurs
ampoules, et chaque pression sur un bouton change la couleur des ampoules
qu'il contrôle : les rouges passent au vert, les vertes passent au bleu,
et les bleues passent au rouge. Chaque ampoule est contrôlée par deux
boutons au maximum. Chaque bouton peut être actionné autant de fois que
souhaité -- jusqu'à ce qu'il casse, naturellement.

Pour l'anniversaire de votre petit cousin dont la couleur préférée est le
rouge, vous voulez passer toutes les ampoules au rouge. En économisant
les pressions sur les boutons, pour ne pas les user prématurément.

#### Objectif

Déterminer le **nombre minimal de pressions** de boutons nécessaires pour 
illuminer la maison en rouge.


#### Entrée

Les instances du problème sont fournies dans des fichiers au format suivant :

- la première ligne est formée de deux entiers `l` et `b` séparés par un
  espace, donnant respectivement les nombres de lampes et de boutons 
  (**1 ≤ `l` ≤ 2·10^5, 0 ≤ `b` ≤ 2·`l`**);

- la deuxième ligne est une chaîne de `l` caractères dans l'ensemble `{R,
  G, B}` représentant la couleur initiale des `l` lampes;

- les `b` lignes suivantes décrivent les `b` boutons : chacune commence
  par un entier `k` (**1 ≤ `k` ≤ `l`**) correspondant au nombre
  d'ampoules contrôlées par le bouton, suivi de `k` entiers distincts
  correspondant aux numéros de ces `k` ampoules.

Les ampoules sont numérotées de 1 à `l`, et chacune apparaît au plus deux
fois dans la description des `b` boutons.


#### Sortie

Un fichier contenant le nombre minimal de pressions de boutons
nécessaires pour passer toutes les ampoules au rouge s'il est possible de
le faire, ou `impossible` sinon.


#### Exemples

Pour l'entrée
```bash
8 6
GBRBRRRG
2 1 4
1 2
4 4 5 6 7
3 5 6 7
1 8
1 8
```
la sortie attendue est
```bash
8
```

Pour l'entrée
```bash
4 3
RGBR
2 1 2
2 2 3
2 3 4
```
la sortie attendue est
```bash
impossible
```

Et pour l'entrée
```bash
4 4
GBRG
2 1 2
2 2 3
2 3 4
1 4
```
la sortie attendue est
```bash
6
```

