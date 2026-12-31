**L3 Informatique -- Programmation efficace**

## Rail-Sud a besoin de vous ! 

#### Le problème

La coopérative Rail-Sud doit poser des rails pour construire une voie
ferrée. Pour cela, elle dispose de rails de différents *types*. Chaque
type de rail se définit par une *longueur* (en mètres) et un *prix* (en
euros). La voie ferrée à construire est caractérisée par sa *longueur*
(en mètres), c'est-à-dire la distance entre les deux villes ou stations à
relier.  Il faut donc commander un ensemble de rails permettant d'obtenir
la bonne longueur -- **attention**, il s'agit bien d'obtenir
**exactement** la bonne longueur, et pas une longueur supérieure.

Votre mission (si vous l'acceptez) est d'optimiser le choix des rails
pour *minimiser leur coût total*. 

#### Objectif

Déterminer le **coût total minimal** des rails nécessaires pour
construire la voie ferrée.

#### Exemples

1. Considérons les 3 types de rails suivants :

| type          |  1  |  2  |  3  |
|:--------------|:---:|:---:|:---:|
| longueur      |  1  |  5  | 10  |
| prix unitaire |  3  |  6  | 10  |

Si la distance à couvrir est de 538m, on peut réaliser la voie ferrée
avec 53 rails de type 3, 1 rail de type 2 et 3 rails de type 1. Le coût
total est alors de 530 + 6 + 9 = 545 euros. 

2. Considérons désormais les 4 types de rails suivants :

| type          |  1  |  2  |  3  |  4  |
|:--------------|:---:|:---:|:---:|:---:|
| longueur      |  1  |  4  |  5  | 10  |
| prix unitaire |  3  |  5  |  6  | 10  |

Si la distance à couvrir est à nouveau de 538m, on peut maintenant
réaliser la voie ferrée avec 53 rails de type 4 et 2 rails de type 2. Le
coût total est alors de 530 + 10 = 540 euros.

3. Considérons les 3 types de rails suivants: 

| type          |  1  |  2  |  3  |
|:--------------|:---:|:---:|:---:|
| longueur      |  2  |  4  | 10  |
| prix unitaire |  3  |  6  | 10  |

Si la distance à couvrir est de 513m, on ne peut pas réaliser la voie
ferrée. 


#### Format d'entrée

Les instances du problème sont fournies dans des fichiers de nom
`xxxx.in` au format suivant :

```bash
n           # distance à couvrir
k           # nombre de types de rails
l1 p1       # longueur et prix du 1er type de rails
l2 p2       # longueur et prix du 2ème type de rails
...
lk pk       # longueur et prix du k-ième type de rails
```

Par exemple, le deuxième exemple ci-dessus sera présenté comme cela :
```bash
538
4
1 3
4 5
5 6
10 10
```

**Bornes sur les paramètres : 1≤`n`≤10^5, 1≤`k`≤10^4, et pour tout `i`, 1≤`li`≤10^4, 1≤`pi`≤10^3.**

#### Format de sortie

Le fichier de sortie correspondant au fichier `xxxx.in` doit s'appeler
`xxxx.out` et contenir une unique ligne, formée d'un entier donnant le
coût minimal d'une solution s'il en existe, ou d'un tiret (`-`) sinon.

Par exemple, la sortie attendue pour le deuxième exemple est :
```bash
540
```
et celle du troisième exemple :
```bash
-
```

#### Instructions de rendu

En plus du programme solution, vous devez fournir un fichier `test.sh`
qui compile le programme si nécessaire, puis l'exécute sur tous les
fichiers `xxxx.in` du répertoire [sample](sample) et compare les
résultats obtenus aux solutions attendues (fichiers `xxxx.ans`).


