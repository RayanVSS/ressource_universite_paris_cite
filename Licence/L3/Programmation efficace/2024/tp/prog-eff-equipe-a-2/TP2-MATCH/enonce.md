**L3 Informatique -- Programmation efficace**

## Un championnat palpitant

Vous participez à l'organisation du championnat du monde de quidditch,
qui s'annonce passionnant... ou pas, sait-on jamais. Vous savez que
l'intérêt du public s'étiole rapidement si la lutte pour la victoire
n'est pas assez serrée, ou pire, en cas de matchs nuls. Vous ne pouvez
financièrement pas prendre le risque d'un fiasco. Vous décidez donc, par
précaution, d'organiser un peu les choses pour assurer le suspens.

Le championnat réunit `N` équipes, qui vont disputer `M` matchs au total.
Chaque match oppose deux équipes. Le vainqueur marque un point, le
vaincu en perd un. 

##### Objectif

Décider l'issue de chaque match de manière à obtenir in fine le
championnat le plus serré possible _(c'est-à-dire tel que l’écart entre
le score des mieux classés et celui des moins bien classés soit minimal)_


##### Entrée 
Les fichiers d’entrée ont le format suivant :

```bash
N   M       # nb d’équipes et de matchs
e1  e’1     # équipes s’affrontant lors du premier match
e2  e’2     # équipes s’affrontant lors du deuxième match
…
eM  e’M     # équipes s’affrontant lors du dernier match
```
Pour chaque `i` entre 1 et `K`, on a : 1 ≤ `ei`, `e’i` ≤ `N`, `ei` ≠ `e’i`.

**Limites : 2 ≤ `N` ≤ 100000, 1 ≤ `M` ≤ 100000**

##### Sortie

Un fichier contenant `M` lignes, la `k`e ligne indiquant le vainqueur du
`k`e match.

#### Exemples

Pour l'entrée
```bash
4 4
1 4
1 3
2 3
2 4
```
une sortie possible est
```bash
4
1
3
2
```

Pour l'entrée
```bash
3 4
1 3
1 3
1 3
1 3
```
une sortie possible est
```bash
3
1
3
1
```

Et pour l'entrée
```bash
5 4
1 2
2 3
1 3
4 5
```
une sortie possible est
```bash
1
2
3
4
```

