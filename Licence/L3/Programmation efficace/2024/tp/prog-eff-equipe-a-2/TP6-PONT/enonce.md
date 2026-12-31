**L3 Informatique -- Programmation efficace**

## Une traversée périlleuse

Un groupe de randonneurs imprudents arrive de nuit au bord d'une rivière,
qui ne peut être traversée que par un pont de singe. Le refuge est sur
l'autre rive... Ils sont épuisés, mais aussi effrayante que soit cette
perspective, ils doivent traverser, aussi vite que possible pour pouvoir
aller se reposer.

Mais le pont est de capacité limitée, et ils ne disposent que d'une seule
torche, nécessaire pour traverser. Ils doivent donc nécessairement
traverser par petits groupes pour ne pas dépasser la capacité du pont, en
restant groupés pour bénéficier de la torche. Ce qui nécessite en général
qu'un randonneur fasse ensuite la traversée inverse pour rapporter la
torche aux suivants. Le sens de l'équilibre et l'épuisement des
randonneurs étant variés, la vitesse à laquelle ils peuvent traverser
l'est également. Chaque groupe de randonneurs qui traverse doit donc
avancer au rythme du plus lent d'entre eux.


##### Objectif 

Déterminer le temps **minimal** nécessaire pour faire traverser tout le
monde.


##### Entrée 

Les instances sont fournies dans des fichiers au format suivant : 

- une première ligne contenant deux entiers `n` et `c`, où `n` est le
  nombre de randonneurs (2 ≤ `n` ≤ 10^4) et `c` la capacité du pont,
  c'est-à-dire le nombre maximal de randonneurs qui peuvent traverser en
  même temps (2 ≤ `c` ≤ 10^4);

- une deuxième ligne contenant `n` entiers `t1`, ..., `tn`, où `ti`
  indique le temps dont le `i`-ème randonneur a besoin pour traverser 
  (1 ≤ `ti` ≤ 10^9 pour tout `i`).

##### Sortie

Le fichier de sortie est constitué d'une seule ligne contenant le temps
minimal nécessaire à la traversée.

##### Exemples

Pour le fichier d'entrée suivant :
```bash
4 2
1 2 10 5
```
la sortie attendue est
```bash
17
```

alors que pour le fichier d'entrée
```bash
4 6
1 2 10 5
```
la sortie attendue est
```bash
10
```



