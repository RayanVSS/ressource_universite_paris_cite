**L3 Informatique -- Programmation efficace -- examen du 22 mai 2025**

## La descente en bus

### Problème 1

On considère un réseau routier décrit par un graphe non-orienté : chaque
sommet représente une ville et chaque arête une route. À cela, on ajoute
l’altitude de chaque ville (ce sont des entiers).

On veut essayer de relier les villes entre elles avec des bus. Néanmoins
nous avons plusieurs contraintes… Afin de ne pas trop consommer de
carburant, un bus ne peut que **descendre** en altitude : on peut aller de
la ville `A` à la ville `B` si et seulement s'il existe une route de `A`
à `B` **et** si l’altitude de `A` est strictement supérieure à celle de
`B`. Toujours par souci d’économie, on voudrait essayer d’avoir le moins
de bus possible en circulation. Enfin, chaque ville doit être desservie
par un et un seul bus : elle peut être le point le départ d’une ligne, le
point d’arrivée d'une, un point de passage… ou même un point isolé avec
un bus qui n’ira nulle part (mais au moins ses habitants auront un joli
bus à admirer).

#### Mission

Trouver comment résoudre ce problème avec un nombre minimal de bus, et
décrire une solution.

#### Entrée

Les instances du problème sont fournies dans des fichiers de nom
`xxxx.in` au format suivant :

```bash
N R         # nombres de villes et de routes
a1          # altitude de la ville 0
a2          # altitude de la ville 1
...
aN          # altitude de la ville N-1
i1 j1       # villes reliées par la route 1 
i2 j2       # villes reliées par la route 2 
...
iR jR       # villes reliées par la route R
```

(attention, les `N` villes sont numérotées de 0 à `N-1`)

**Limites : 1 ≤ `N` ≤ 10^4, 0 ≤ `R` ≤ 10^7**

#### Sortie

Le fichier de sortie correspondant au fichier `xxxx.in` doit s'appeler
`xxxx.out1` et respecter le format suivant :

```bash
M           # nombre minimal de lignes de bus
b11 b12 ... # trajet de la ligne de bus 1 
b21 b22 ... # trajet de la ligne de bus 2
...
bM1 bM2 ... # trajet de la ligne de bus M
```

#### Exemples

Par exemple, pour le fichier d'entrée suivant :
```bash
5 6
1
2
3
2
5
4 2
4 1
3 2
3 1
4 3
2 1
```

une sortie possible est :
```bash
3
4 2 3
1
0
```

(on rappelle que les villes sont numérotées de 0 à `N`-1, soit 4 ici)

Et pour le fichier suivant :
```bash
7 7
3
1
3
5
1
0
2
3 2
2 4
2 6
3 1
1 5
4 5
0 4
```

une sortie possible est :
```bash
3
3 2 6
0 4 5
1
```


### Problème 2

On nous impose encore des économies... nous n'avons plus qu'un seul bus.
Comment peut-on l'utiliser au mieux? C'est-à-dire que l'on cherche avec
ce bus à desservir le maximum de villes (toujours en descendant et sans
passer deux fois par une même ville).

#### Mission

Trouver le nombre maximal de villes pouvant être desservies, et décrire
une solution. 


#### Entrée

Même format que pour le problème 1.

#### Sortie

Le fichier de sortie correspondant au fichier `xxxx.in` doit s'appeler
`xxxx.out2` et respecter le format suivant :

```bash
L              # longueur maximale de la ligne de bus
v1 v2 ... vL   # trajet de la ligne de bus
```

#### Exemples

Pour les deux exemples précédents, on peut avoir les sorties suivantes :

```bash
3
4 2 1
```

et

```bash
4
3 2 4 5
```

### Modalités de rendu

Le rendu doit être effectué sur moodle avant 12h.

En plus du code de votre solution, il doit contenir un script `test.sh`
dont l'exécution compile les fichiers sources si nécessaire, puis exécute
votre programme sur chaque fichier `*.in` contenu dans un répertoire
passé en paramètre.

Vous pouvez si vous le souhaitez joindre également un programme de
vérification des solutions -- vérification que la valeur numérique
obtenue est conforme à celle du fichier solution `*.ans1` ou `*.ans2`,
et vérification de la conformité des chemins proposés -- et l'appeler
depuis le script `test.sh`.

