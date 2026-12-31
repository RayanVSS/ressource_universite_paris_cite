# Programmation logique et par contraintes

[modalite-slides.pdf](modalite-slides.pdf)

# Premier partie

<u>[***https://www.irif.fr/~buccia/COURS/PLC/***](https://www.irif.fr/~buccia/COURS/PLC/)</u>

# Cours

## CM1

[cours1.pdf](cours1.pdf)

## Exemple pour les base : Trouver le minimum d’une liste

### Décomposition top-down

**Problème :** trouver le minimum d’une liste d’entiers `L`.

1. Relation de base :
    
    « N est le minimum de L »
    
2. Décomposition :
    - `N ∈ L`
    - `N` est plus petit que tout élément de `L`.
3. Plus de détails :
    - `N` est un élément de `L` si :
        - `N` est la tête de `L`, ou
        - `N` est un élément du reste de `L`.
    - `N` est plus petit que tout élément de `L` si :
        - `N` < tête de `L`, et
        - `N` est plus petit que tout élément du reste.

👉 Exemple concret :

- Pour `L = [3, 5, 2]`, Prolog établit que `2` est bien dans la liste et qu’il est inférieur à `3` et `5`.

### Programme correspondant

```prolog
minimum(N,L) :- element(N,L), plus_petit(N,L).

element(N,[M|L]) :- N = M ; element(N,L).

plus_petit(_,[]).
plus_petit(N,[M|L]) :- N =< M, plus_petit(N,L).

```

### Variante (plus efficace)

```prolog
minimum2(N,[N]).
minimum2(N,[N|H]) :- minimum2(M,H), N < M.
minimum2(M,[N|H]) :- minimum2(M,H), N >= M.

```

---

## Exemple pour les base : généalogie

### Assertions

```prolog
/* bio(nom,sexe,naissance,décès,pere,mere) */
bio(louis13,h,1601,1643,henri4,marie_medicis).
bio(elisabeth_france,f,1603,1644,henri4,marie_medicis).
bio(louis14,h,1638,1715,louis13,anne_autriche).

```

### Règles

```prolog
/* pere(pere,enfant) */
pere(X,Y) :- bio(Y,_,_,_,X,_).

/* age(personne,age) */
age(X,Y) :- bio(X,_,N,D,_,_), Y is D - N.

```

### Requêtes

- **Date de naissance de Louis XIV :**

```prolog
?- bio(louis14,_,X,_,_,_).
X = 1638

```

- **Qui est le père de Louis XIII ?**

```prolog
?- pere(X,louis13).
X = henri4

```

👉 Exemple pratique :

On peut demander « Qui a survécu à qui ? » en comparant les dates dans la base.

---

## Exemple pour les base : Graphe orienté

### Assertions

```prolog
/* arc(source,destination) */
arc(a,b). arc(a,e). arc(b,e). arc(c,e). arc(e,d). arc(d,a).

```

### Règles

```prolog
/* Connexité */
connexe(X,Y) :- arc(X,Y).
connexe(X,Y) :- arc(X,Z), connexe(Z,Y).

```

### Requêtes

- Quels sont les voisins de `a` ?

```prolog
?- arc(a,X).
X = b ;
X = e.

```

- Existe-t-il un chemin de `a` à `c` ?

```prolog
?- connexe(a,c).

```

---

## Syntaxe de Prolog

### Composants

- **Constantes** : identificateurs commençant par une minuscule.
- **Variables** : identificateurs commençant par une majuscule ou `_`.
- **Nombres** : écrits en notation décimale.
- **Ponctuation** :
    - `:-` : définit une règle
    - `,` : et logique
    - `.` : fin de ligne
    - `( )` : groupement d'expressions
    - `;` : ou logique

### Exemple

```prolog
p(X,q(X,_,_)).

```

Ici, `q(X,_,_)` est un terme à 3 arguments (exemple d’arbre binaire étiqueté).

---

## Sémantique opérationnelle (a finir)

### Notions principales

- **Unification** : associer deux termes via une substitution.
- **Arbre de dérivation** : exploration des buts possibles.
- **Ordre des clauses** : important pour éviter des boucles infinies.

👉 Exemple :

```prolog
p(X):- p(X).
p(a).

```

→ boucle infinie.

Mais si on inverse :

```prolog
p(a).
p(X):- p(X).

```

→ résultat correct : `X = a`.

---

## Arithmétique en Prolog

### Opérateurs prédéfinis

- `+` addition
- `-` soustraction
- `*` multiplication
- `/` division
- `//` division entière
- `mod` reste de division

### Exemple

```prolog
?- X = 4 + 3.
X = 4 + 3   % pas encore évalué

?- Y is 4 + 3.
Y = 7       % évalué

```

⚠️ **Attention** : `is` est nécessaire pour forcer l’évaluation arithmétique.

---

## Prédicats sur les nombres

- `X > Y`
- `X < Y`
- `X >= Y`
- `X =< Y`
- `X =:= Y` (égalité numérique)
- `X =\= Y` (différence numérique)

👉 Exemple :

```prolog
?- 3*2+7 mod 4 =< 11-3.
No

```

---

## Différents types d’égalité/inégalité

- `=` : unification
- `=:=` : test d’égalité numérique (après calcul)
- `==` : test d’égalité syntaxique (sans calcul)
- `\=`:  test l’inégalité

👉 Exemple :

```prolog
?- 1 + 3 =:= 3 + 1.
Yes
?- 1 + 3 = 3 + 1.
No

```

---

## CM2

[cours2.pdf](cours2.pdf)

## Choix des prédicats

### Exemple 1 : Modéliser des préférences alimentaires

- **Objets (symboles de fonction)** :
    
    `adam/0, pomme/0, clara/0, carotte/0, olivier/0, orange/0`
    
- **Relations (symboles de prédicat)** :
    
    `fruit/1, legume/1, aime/2, bonne_sante/1`
    

**Programme :**

```prolog
aime(adam,pomme).
aime(clara,carotte).
aime(olivier,orange).

fruit(pomme).
fruit(orange).
legume(carotte).

bonne_sante(X):-aime(X,Y), fruit(Y).

```

👉 Exemple d’utilisation :

```prolog
?- bonne_sante(adam).
Yes

```

### Variante avec prédicat `est_instance_de`

- **Objets** :
    
    `adam/0, pomme/0, clara/0, carotte/0, olivier/0, orange/0, fruit/0, legume/0`
    
- **Relations** :
    
    `aime/2, bonne_sante/1, est_instance_de/2`
    

**Programme :**

```prolog
aime(adam,pomme).
aime(clara,carotte).
aime(olivier,orange).

est_instance_de(pomme,fruit).
est_instance_de(orange,fruit).
est_instance_de(carotte,legume).

bonne_sante(X):-aime(X,Y), est_instance_de(Y,fruit).

```

---

## Exemple : Modélisation d’arbres binaires

### Définitions

- Un **arbre binaire** est :
    - soit une feuille,
    - soit un nœud avec deux sous-arbres.
- **Hauteur** :
    - `0` pour une feuille,
    - `max(hauteur fils gauche, hauteur fils droit) + 1` pour un nœud.
- **Taille** :
    - `0` pour une feuille,
    - `taille fils gauche + taille fils droit + 1` pour un nœud.

### Symboles de fonction

- `feuille/0`
- `noeud/2`

Exemple de terme :

```prolog
noeud(noeud(feuille,feuille),feuille).

```

→ représente un arbre avec un nœud ayant un fils gauche (nœud avec deux feuilles) et un fils droit (feuille).

### Programme Prolog

```prolog
hauteur(feuille,0).
hauteur(noeud(T1,T2), R) :-
    hauteur(T1,H1), hauteur(T2,H2),
    max(H1,H2,S), R is S+1.

taille(feuille,0).
taille(noeud(T1,T2), R) :-
    taille(T1,R1), taille(T2,R2),
    R is R1 + R2 + 1.

```

👉 Exemple :

```prolog
?- taille(noeud(noeud(feuille,feuille),feuille),X).
X = 3

```

---

## Sémantique de Prolog

### Sémantique opérationnelle : ⟦P⟧$^o$$^p$

- Ensemble des **atomes clos** obtenus via des arbres de dérivation.
- Exemple :

```prolog
pair(zero).
pair(succ(succ(X))) :- pair(X).

```

→ Ensemble succès: ⟦P⟧$^o$$^p$ = {`pair(zero)`, `pair(succ(succ(zero)))`, …}

### Sémantique déclarative ⟦P⟧$^d$$^e$$^c$

- Ensemble des **conséquences logiques** du programme.
- Exemple :

```prolog
homme(socrate).
mortel(X):-homme(X).

```

→ Sémantique déclarative : ⟦P⟧$^d$$^e$$^c$ ={`homme(socrate)`, `mortel(socrate)`}

### Correction et complétude ⟦P⟧$^e$$^f$$^f$

- Théorème :
    
    > Pour tout programme P, ⟦P⟧$^o$$^p$ = ⟦P⟧$^d$$^e$ $^c$
    > 
- En pratique :
    - L’interpréteur Prolog peut être **incomplet** (non exploration de certaines branches, coupures,).
    - Exemple :
        
        ```prolog
        p(X):-p(X).
        p(a).
        
        ```
        
        Ici, la sémantique opérationnelle donnerait `p(a)`, mais l’interpréteur va **boucler a l’infinie**.
        
        → ⟦P⟧$^e$$^f$$^f$  = ∅ alors que ⟦P⟧$^o$$^p$ = ⟦P⟧$^d$$^e$ $^c$  = {p(a)}
        

---

## Conséquence logique

<u>Définition:</u> conséquence logique. Une formule F est conséquence logique d'un ensemble de formule S si tout modèle de S est aussi un modèle de F.

<u>Exemple:</u> Prenons un programme Prolog simple:

```prolog
homme(jean).
homme(pierre).
mortel(X) :- homme(X).
```

Dans ce programme, `mortel(jean)` est une conséquence logique de l'ensemble des clauses, car tout modèle qui satisfait les faits `homme(jean)` et la règle `mortel(X) :- homme(X)` satisfait également `mortel(jean)`.

---

## Les listes en Prolog

### Représentation

- `[]` : liste vide
- `[Head|Tail]` : liste composée d’une tête et d’une queue

Exemples :

- `[3, 'hello'] = [3 | ['hello' | []]]`
- `[a,b,c] = [a | [b,c]]`

### Opérations classiques

### Appartenance

```prolog
member(X,[X|_]).
member(X,[_|L]) :- member(X,L).

```

Exemple :

```prolog
?- member(b,[a,b,c]).
Yes

```

### Concaténation

```prolog
append([],L,L).
append([X|L],L2,[X|L3]) :- append(L,L2,L3).

```

Exemple :

```prolog
?- append([a,b],[c,d],L).
L = [a,b,c,d]

```

### Suppression

```prolog
delete(X,[X|Q],Q).
delete(X,[Y|Q],[Y|Q1]) :- delete(X,Q,Q1).

```

Exemple :

```prolog
?- delete(a,[a,b,a],L).
L = [b,a] ;
L = [a,b]

```

### Insertion

```prolog
inserer(X,L,[X|L]).
inserer(X,[Y|L],[Y|G]) :- inserer(X,L,G).

```

Exemple :

```prolog
?- inserer(a,[b,c],L).
L = [a,b,c] ;
L = [b,a,c] ;
L = [b,c,a]

```

---

## Module lists de ECLiPSe

```prolog
use_module(library(lists))
```

### liste des fonctions

- `checklist/2` - Vérifie si un prédicat est vrai pour tous les éléments d'une liste
- `flatten/2` - Transforme une liste imbriquée en une liste plate
- `flatten/3` - Transforme une liste imbriquée en une liste plate avec un accumulateur
- `collection_to_list/2` - Convertit une collection en liste
- `halve/3` - Divise une liste en deux parties égales
- `intersection/3` - Trouve les éléments communs à deux listes
- `maplist/3` - Applique un prédicat à chaque élément d'une liste
- `print_list/1` - Affiche les éléments d'une liste
- `select/3` - Sélectionne un élément d'une liste et retourne la liste restante
- `shuffle/2` - Mélange aléatoirement une liste
- `splice/3` - Insère une liste à l'intérieur d'une autre liste
- `subset/2` - Vérifie si une liste est un sous-ensemble d'une autre
- `union/3` - Combine deux listes sans doublons
- `append/3` - Concatène deux listes
- `delete/3` - Supprime un élément d'une liste
- `length/2` - Calcule la longueur d'une liste
- `member/2` - Vérifie si un élément appartient à une liste
- `memberchk/2`   - Vérifie si un élément appartient à une liste (sans backtracking)
- `nonmember/2` - Vérifie si un élément n'appartient pas à une liste
- `subtract/3` - Soustrait une liste d'une autre liste
- `reverse/2` - Inverse l'ordre des éléments d'une liste

---

## Backtracking

### Principe

- Prolog explore les arbres **en profondeur d’abord**.
- Lorsqu’une solution est trouvée, il revient en arrière (*backtrack*) pour chercher d’autres solutions.

### Exemple 1 : Permutations

```prolog
insert(X,L,[X|L]).
insert(X,[Y|L],[Y|R]) :- insert(X,L,R).

perm([],[]).
perm([X|L],R) :- perm(L,S), insert(X,S,R).

```

👉 Exemple d’utilisation :

```prolog
?- perm([a,b,c],L).
L = [a,b,c] ;
L = [a,c,b] ;
L = [b,a,c] ;
...

```

### Exemple 2 : Sélection

```prolog
selection(_,0,[]).
selection([X|L],N,[X|R]) :- N>0, P is N-1, selection(L,P,R).
selection([_|L],N,R) :- N>0, selection(L,N,R).

```

👉 Permet de choisir **k éléments parmi une liste**.

---

## Logique du premier ordre (a finir)

### Syntaxe

- **Termes** : variables, constantes, fonctions appliquées à des termes.
- **Formules** : atomes `p(t1,...,tn)`, connecteurs logiques (¬, ∨, ∧, →), quantificateurs (∀, ∃).

👉 Exemple de formule :

```
∀x (pair(x) → diviseur(succ(succ(zero)), x))

```

### Interprétations

- Domaine `D`.
- Chaque fonction et prédicat reçoit une interprétation.

👉 Exemple standard :

- `D = ℕ`
- `[[zero]] = 0`
- `[[succ]](n) = n+1`
- `[[pair]] = {n | n pair}`

### Modèles

- Une interprétation est un **modèle** d’une formule si elle la rend vraie.
- Exemple :
    - `∀x pair(x) → pair(succ(succ(x)))` est vraie dans l’interprétation standard des entiers.

---

## CM3

[cours3.pdf](cours3.pdf)

## Tracer un but (rajouter un exemple et rajouter un arbre de dérivation)

- Prolog permet de visualiser les calculs avec le prédicat prédéfini **`trace/0`**.
- Pour quitter : **`notrace/0`**.

Lorsqu’on trace un but, Prolog affiche des messages qui représentent la construction de l’arbre de recherche.

### Types de messages

- **`call p(t1,...,tn)`** : on cherche une clause dont la tête s’unifie avec `p(t1,...,tn)`.
- **`exit p(t1,...,tn)`** : le but a été prouvé.
- **`redo p(t1,...,tn)`** : retour arrière (*backtracking*), on tente une autre clause.
- **`fail p(t1,...,tn)`** : aucun moyen d’unifier, échec.

👉 Exemple :

```prolog
q(a).
q(b).
r(b).
r(c).
p(X) :- q(X), r(X).

```

But :

```prolog
?- p(X).

```

Le trace affichera successivement les appels et backtracks de `q(X)` et `r(X)`.

---

## Disjonction

Une disjonction est une **abréviation**.

```prolog
tete :- p1 ; p2 ; ... ; pn.

```

équivaut à :

```prolog
tete :- p1.
tete :- p2.
...
tete :- pn.

```

⚠️ L’ordre des clauses est important.

### Exemple

```prolog
boucle :- boucle.
test1 :- boucle ; true.
test2 :- true ; boucle.

```

- `test1.` → boucle infinie.
- `test2.` → termine avec succès.

👉 Exemple  :

```prolog
parent(X,Y) :- bio(Y,_,_,_,X,_); bio(Y,_,_,_,_,X).

```

---

## Contrôle du retour en arrière : la coupure (`!`) (rajouter un arbre de dérivation)

- Par défaut, Prolog **backtrack** pour explorer toutes les solutions.
- Cela peut être **inefficace**.
- La **coupure** `!` permet de **couper** des branches de l’arbre.

### Exemple : Maximum de deux entiers

Sans coupure :

```prolog
max(X,Y,X) :- X >= Y.
max(X,Y,Y) :- X < Y.

```

Avec coupure (exclusion mutuelle) :

```prolog
max(X,Y,X) :- X >= Y, !.
max(X,Y,Y).

```

👉 Ainsi, dès que `X >= Y` est vrai, on ne teste plus la deuxième clause.

### Autres usages de `!`

- **Membre unique** :

```prolog
membre(X,[X|_]) :- !.
membre(X,[_|L]) :- membre(X,L).

```

- **Insertion sans doublons** :

```prolog
ajouter(X,L,L) :- membre(X,L), !.
ajouter(X,L,[X|L]).

```

---

## If-Then-Else

Prolog propose une macro basée sur la coupure :

```prolog
if P then Q else R

```

s’écrit :

```prolog
P -> Q ; R.

```

et équivaut à :

```prolog
P -> Q ; R :- P, !, Q.
P -> Q ; R :- R.

```

### Exemple

```prolog
max(X,Y,Z) :- X >= Y -> Z = X ; Z = Y.

```

👉 Exemple interactif :

```prolog
boucle :-
    write("Entrez un entier: "),
    read(N),
    (N == 0 -> true ; boucle).

```

---

## La négation

Prolog fournit une **négation par échec** avec `not/1`.

- **`not(B)` réussit** si l’arbre de dérivation de `B` est fini et **sans succès**.
- Ce n’est **pas la négation logique classique**.

### Définition

```prolog
not(B) :- B, !, fail.
not(_).

```

### Exemple

```prolog
marie(francois).
etudiant(rene).

etudiant_celibataire(X) :-
    etudiant(X),
    not(marie(X)).

```

- `?- etudiant_celibataire(rene).` → Yes
- `?- etudiant_celibataire(X).` → No (car Prolog ne sait pas instancier avant la négation).

👉 Important : la négation doit être utilisée **après instanciation des variables**.

---

## Entrée/Sortie

- Prolog utilise des **flux (streams)** :
    - `stdin` (entrée standard),
    - `stdout` (sortie standard).

### Prédicats de base

- `open(File,Mode,S)` : ouvre un fichier (`read` ou `write`).
- `read(S,X)` : lit un terme.
- `write(S,X)` : écrit un terme.
- `close(S)` : ferme un flux.

### Exemple 1 : cube

```prolog
cube :-
    write("Entrez un nombre (ou stop): "),
    read(X),
    process(X).

process(stop).
process(N) :-
    C is N*N*N,
    write("Le cube de "), write(N),
    write(" est: "), write(C), nl,
    cube.

```

### Exemple 2 : lecture fichier

```prolog
read_data(File,Result) :-
    open(File,read,S),
    read(S,X),
    read_data_lp(S,X,Result),
    close(S).

read_data_lp(_,end_of_file,[]) :- !.
read_data_lp(S,X,[X|R]) :-
    read(S,Y),
    read_data_lp(S,Y,R).

```

---

## Prédicats du second ordre

- **`bagof(X,P,L)`** : liste `L` de toutes les instances de `X` pour lesquelles `P` est vrai.
- **`setof(X,P,L)`** : comme `bagof`, mais trie et enlève les doublons.

### Exemple

```prolog
age(marie,5).
age(anne,5).
age(paul,7).
age(marc,10).

```

- `?- bagof(Enfant, age(Enfant,5), Liste).`
    
    → `Liste = [marie, anne]`
    
- `?- bagof(Enfant, age(Enfant,Age), Liste).`
    
    → Solutions :
    
    - `Age = 5, Liste = [marie,anne]`
    - `Age = 7, Liste = [paul]`
    - `Age = 10, Liste = [marc]`
- `?- setof(Enfant, age(Enfant,Age), Liste).`
    
    → Même chose que `bagof` mais ordonné.
    

---

## CM4

[cours4.pdf](cours4.pdf)

## Remarques sur la coupure `!`

### Exemple : maximum de deux entiers

```prolog
/* max avec coupure */
max(X,Y,X) :- X >= Y, !.
max(X,Y,Y).

```

⚠️ Si on place la coupure avant le test :

```prolog
/* version incorrecte */
max(X,Y,X) :- !, X >= Y.
max(X,Y,Y).

```

Alors :

```prolog
?- max(1,2,R).
R = 1   % mauvais résultat

```

👉 **Règle** : placer la coupure **après le test**, pour exploiter l’exclusion mutuelle et l’exhaustivité.

### Exemple : intersection de listes

Sans coupure :

```prolog
inter([],T,[]).
inter([C|G],T,[C|P]) :- member(C,T), inter(G,T,P).
inter([C|G],T,R) :- not(member(C,T)), inter(G,T,R).

```

Avec coupure :

```prolog
inter([],T,[]).
inter([C|G],T,[C|P]) :- member(C,T), !, inter(G,T,P).
inter([_|G],T,R) :- inter(G,T,R).

```

👉 Exemple d’utilisation :

```prolog
?- inter([2,1,4],[1,3,4],X).
X = [1,4]

```

### Exemple : calcul d’ECTS

Sans coupure :

```prolog
ects_sem(X,[],0).
ects_sem(X,[Y|G],N) :- ue(Y,M,X), ects_sem(X,G,K), N is M+K.
ects_sem(X,[Y|G],N) :- ue(Y,M,Z), X =\= Z, ects_sem(X,G,N).

```

Avec coupure :

```prolog
ects_sem(X,[],0).
ects_sem(X,[Y|G],N) :- ue(Y,M,X), !, ects_sem(X,G,K), N is M+K.
ects_sem(X,[Y|G],N) :- ue(Y,M,Z), ects_sem(X,G,N).

```

👉 Exemple :

```prolog
ue(an1,3,1). ue(ia,6,1). ue(ig,6,2).

?- ects_sem(1,[an1,ia,ig],X).
X = 9

```

### Coupure en tête de règle

```prolog
f(0,1) :- !.
f(N,R) :- P is N-1, f(P,Q), R is N*Q.

```

Équivalent à :

```prolog
f(N,1) :- N = 0, !.
f(N,R) :- P is N-1, f(P,Q), R is N*Q.

```

---

## Algorithme d’unification (rajouter un arbre de dérivation)

### Idée

Entrée : deux termes `t1` et `t2`.

Sortie : substitution `σ` (mgu) si elle existe, sinon échec.

1. Empiler `(t1,t2)`
2. Tant que pile non vide :
    - Dépiler `(u,v)`
    - Cas :
        1. `u` variable sans occurrence dans `v` → substituer.
        2. `v` variable sans occurrence dans `u` → substituer.
        3. `u` et `v` identiques → continuer.
        4. `u = f(u1,…,un)` et `v = f(v1,…,vn)` → empiler `(ui,vi)`.
        5. Sinon → échec.

👉 Exemple :

```
f(g(X,A,h(X,b)),Z) = f(g(A,b,Z),Y)

```

---

## Spécification d’un prédicat : entrées/sorties

- **Entrée** : argument clos lors de l’appel `+`
- **Sortie** : argument instancié au moment de la sortie `-`

### Exemple : factorielle

```prolog
fact(0,1).
fact(N,R) :- N>0, M is N-1, fact(M,P), R is P*N.

```

Spécification :

```
fact(+N, -R)

```

### Erreurs typiques

```
?- X is Y+4.   % Y non instancié → instantiation error

```

### Exemple sans entrées/sorties fixes

Concaténation :

```prolog
concat([],L,L).
concat([X|L],G,[X|H]) :- concat(L,G,H).

```

Exemples :

```prolog
?- concat([1,2],[3],L).
L = [1,2,3]

?- concat(L,[3],[1,2,3]).
L = [1,2]

```

👉 Spécification :

```
concat(?L1, ?L2, ?L3)

```

---

## Algorithmes “générer et tester”

- Prolog explore plusieurs configurations par **backtracking**.
- Utilisable pour : coloriage de graphe, Sudoku, carrés magiques, **N reines**, automates.

### Problème des N reines

- Placer `n` reines sur un échiquier `n×n` sans attaque mutuelle.
- Représentation : permutation `[Q1,...,Qn]`, où `Qi` = colonne de la reine sur la ligne `i`.

👉 Exemple `n=4`:

```
[3,1,4,2]   ou   [2,4,1,3]

```

### Étapes

1. Générer une permutation de `[1..n]`.
2. Calculer diagonales `D = [i - Qi]` et anti-diagonales `S = [i + Qi]`.
3. Vérifier que `D` et `S` ont tous des éléments distincts.

### Programme

```prolog
perm([],[]).
perm([X|L],Z) :- perm(L,W), insertion(X,W,Z).

insertion(X,L,[X|L]).
insertion(X,[Y|L],[Y|G]) :- insertion(X,L,G).

combiner([],[],[],[]).
combiner([I|Is],[Q|Qs],[S|Ss],[D|Ds]) :-
    S is I+Q, D is I-Q,
    combiner(Is,Qs,Ss,Ds).

tous_diff([_]).
tous_diff([X|Y]) :- not(member(X,Y)), tous_diff(Y).

resout(P) :-
    perm([1,2,3,4],P),
    combiner([1,2,3,4],P,S,D),
    tous_diff(S), tous_diff(D).

```

👉 Exemple :

```prolog
?- resout(X).
X = [3,1,4,2] ;
X = [2,4,1,3]

```

---

## Automates non déterministes (AFND) (rajouter un arbre de dérivation)

![image.png](image.png)

### Exemple

Automate avec transitions :

```prolog
init(e0).
final(e1). final(e2).

delta(e0,a,e0). delta(e0,a,e1). delta(e0,a,e2).
delta(e1,b,e1). delta(e1,a,e2).
delta(e2,a,e1). delta(e2,c,e2).

```

### Reconnaissance

```prolog
parse(L) :- init(S), accepte(S,L).

accepte(X,[]) :- final(X).
accepte(X,[A|B]) :- delta(X,A,Y), accepte(Y,B).

```

👉 Exemple :

```prolog
?- parse([a]).
Yes

```

---

## Prédicats pour tester les termes

- `integer/1` : test entier
- `number/1` : test nombre
- `atomic/1` : test constante
- `var/1` : test variable non instanciée
- `nonvar/1` : test non variable
- `compound/1` : test terme composé
- `ground/1` : test terme sans variables

```prolog
% integer/1 - teste si l'argument est un entier
?- integer(42).
true.
?- integer(3.14).
false.
?- integer(X).
false.

% number/1 - teste si l'argument est un nombre (entier ou réel)
?- number(42).
true.
?- number(3.14).
true.
?- number(a).
false.

% atomic/1 - teste si l'argument est une constante (nombre, atome)
?- atomic(42).
true.
?- atomic(abc).
true.
?- atomic(f(a,b)).
false.

% var/1 - teste si l'argument est une variable non instanciée
?- var(X).
true.
?- X = 5, var(X).
false.

% nonvar/1 - teste si l'argument n'est pas une variable non instanciée
?- nonvar(42).
true.
?- nonvar(X).
false.
?- X = 5, nonvar(X).
true.

% compound/1 - teste si l'argument est un terme composé
?- compound(f(a,b)).
true.
?- compound(42).
false.
?- compound([a,b,c]).
true.  % Les listes sont des termes composés

% ground/1 - teste si le terme ne contient aucune variable
?- ground(f(a,b)).
true.
?- ground(f(X,b)).
false.
?- ground([1,2,3]).
true.
?- ground([1,X,3]).
false.
```

---

## Prédicats pour manipuler les termes

- **`functor/3`** : obtenir foncteur et arité  ***(+, -, -) ou (-, +, +)***

dans: `pere(paul, jean).` 

- Ici, le **functor** est `pere`.
- L’**arité** est `2` (deux arguments : `paul`, `jean`).
- On parle donc du prédicat `pere/2`.

```prolog
?- functor(pere(jean,isa),F,A).
F = pere, A = 2

?- functor(T, pere, 2).
T = pere(X, Y).
```

- **`arg/3`** : accéder au i-ème argument
    
    ```prolog
    ?- arg(1,pere(jean,isa),X).
    X = jean
    
    ```
    
- **`=../2`** : conversion terme/liste
    
    ```prolog
    ?- pere(jean,isa) =.. L.
    L = [pere,jean,isa]
    
    ?- Q=..[+,X,Y].
    Q = X+Y
    ```
    

---

## Exemple : Map et Filter

### Map

```prolog
map([],_,[]).
map([X|L],T,[Y|R]) :- Q =.. [T,X,Y], Q, map(L,T,R).

carre(X,Y) :- Y is X*X.
double(X,Y) :- Y is 2*X.

?- map([2,4,3],carre,L).
L = [4,16,9]

```

### Filter

```prolog
filtre([],_,[]).
filtre([X|L],G,[X|R]) :- T=..[G,X], T, filtre(L,G,R).
filtre([X|L],G,R) :- T=..[G,X], not(T), filtre(L,G,R).

positif(X) :- X>0.
pair(X) :- (X mod 2) =:= 0.

?- filtre([1,-3,7,-2],positif,L).
L = [1,7]
?- filtre([1,-3,7,-2],pair,L).
L = [-2]

```

---

## Reprogrammation de l’unification

**Unifier** deux termes = trouver une substitution des variables qui les rend identiques.

Par exemple :

```prolog
?- X = f(a,Y).
X = f(a, Y).

?- f(a,b) = f(a,Y).
Y = b.
```

Exemple simplifié en Prolog :

```prolog
unify(X,Y) :- var(X), X=Y.
unify(X,Y) :- var(Y), Y=X.
unify(X,Y) :- atomic(X), atomic(Y), X=Y.
unify(X,Y) :- compound(X), compound(Y), termUnify(X,Y).

termUnify(X,Y) :-
    functor(X,F,N), functor(Y,F,N),
    argUnify(N,X,Y).

argUnify(0,_,_).
argUnify(N,X,Y) :-
    N>0, arg(N,X,AX), arg(N,Y,AY),
    unify(AX,AY),
    N1 is N-1, argUnify(N1,X,Y).

```

---

## CM5

[cours5.pdf](cours5.pdf)

## Introduction aux jeux combinatoires

- Deux joueurs `J` et `O` alternent leurs coups.
- Le jeu est défini par :
    - Un ensemble `P` de positions.
    - Des fonctions de transition `fJ, fO : P → 2P` (mouvements possibles).
    - Une **position finale** est atteinte lorsque `f(p) = ∅`.
- Le joueur qui ne peut plus jouer **perd**.
- Chaque partie se termine en un nombre fini de coups.

**Classification des positions :**

1. Si `p` est finale → `p ∈ P` (perdante).
2. Si `∃ p′ ∈ f(p)` tel que `p′ ∈ P` → `p ∈ G` (gagnante).
3. Si `∀ p′ ∈ f(p), p′ ∈ G` → `p ∈ P`.

C’est une partition : `G ∪ P = Partition` et `G ∩ P = ∅`.

---

## Jeux soustractifs (rajouter L’arbre de jeu)

### Le jeu soustractif 1-2-3

- Une position est un **nombre naturel**.
- À chaque tour, un joueur soustrait `1`, `2` ou `3` (sans passer sous 0).
- Le joueur qui atteint `0` **perd**.

**Exemples de positions gagnantes/perdantes :**

- `P0 = {0}`, `G0 = {1,2,3}`
- `P1 = {0,4}`, `G1 = {1,2,3,5,6,7}`
- `P2 = {0,4,8}`, `G2 = {1,2,3,5,6,7,9,10,11}`

👉 Exemple : à partir de `n0 = 5`, on peut construire un arbre de jeu.

---

## Implémentation en Prolog

```prolog
% Définition des mouvements
move(X,Y) :- (X > 0, Y is X-1);
             (X > 1, Y is X-2);
             (X > 2, Y is X-3).

% Jouer un coup gagnant si possible
joue(X,Y) :- (move(X,Y), not(gagne(Y))); move(X,Y).

```

### Le prédicat `gagne/1`

**Version intelligente :**

```prolog
gagne(X) :- X mod 4 =\= 0.

```

**Version force brute (sans mémoire) :**

```prolog
gagne(X) :- move(X,Y), not(gagne(Y)).

```

**Version force brute (avec mémoire) :**

```prolog
:- dynamic gagne/1.

gagne(X) :- move(X,Y),
            not(gagne(Y)),
            asserta(gagne(X)).

```

### Benchmarks

- Version intelligente : immédiate (`O(1)`).
- Version brute : très lente (ex : `gagne(35)` peut prendre ~40s).
- Version brute + mémoire : plus rapide, mais risque de **débordement mémoire** sur de grands nombres.

---

## Le jeu de Nim

![ob_11d83e_capture-nim-allu.JPG](ob_11d83e_capture-nim-allu.jpg)

### Définition

- Une position est une **liste de tas** d’allumettes (ou d’entiers).
- À chaque tour : choisir un tas et enlever au moins une unité.
- Quand tous les tas sont vides → le joueur courant perd.

### Somme de Nim et stratégie gagnante

- **Somme de Nim** = XOR bit à bit de toutes les piles.

![image.png](image%201.png)

Exemple : Nim-somme de `(1,3,5,7)`

```
1 = 001
3 = 011
5 = 101
7 = 111
-----------
XOR = 000 (donc position perdante)

```

**Propriété :**

- Si la somme de Nim = 0 → position **perdante**.
- Si ≠ 0 → position **gagnante**.

👉 Exemple pratique : `(2,4,6)` → Nim-somme ≠ 0 → gagnant.

---

## La tablette de chocolat, Chomp

![Chomp_gameplay.png](Chomp_gameplay.png)

### Règle du jeu

- Plateau initial = matrice `n × m`.
- Jouer en choisissant une case `[i,j]`.
- Toutes les cases **au-dessus et à droite** disparaissent.
- Le joueur qui se retrouve avec la case `(n,1)` a perdu.

### Proposition et preuve

- **Théorème** : la position initiale est toujours gagnante.
- **Preuve par l’absurde** : si elle était perdante, le premier joueur aurait toujours un coup gagnant possible.

### Implémentation brute force

- Aucune stratégie “intelligente” (c.à.d. peu coûteuse) n’est connue pour chomp. Il ne reste que la stratégie “force brute”:

```prolog
:- dynamic gagne/1.

gagne(L) :- all_zero(L).
gagne(L) :- move(L,G), not(gagne(G)), asserta(gagne(L)).

gagne(N,M) :- genere(N,M,L), gagne(L).

```

### Benchmarks Chomp

Exemple :

```prolog
?- gagne(6,7).
Yes (8.41s cpu).

```

On peut ensuite rechercher les coups gagnants.

---

## Au-delà des jeux combinatoires

### Évaluation d’une position

- Certains jeux ne sont pas strictement combinatoires (nuls possibles, cycles…).
- On utilise alors des **fonctions heuristiques** *(fonctions d'évaluation approximatives utilisées quand une analyse exhaustive est impossible.)*

### Fonctions heuristiques (h : P → Z)

Plutôt que d’explorer l’arbre de jeu jusqu’aux feuilles *(ce qui est en général irréaliste)*, on l’explore jusqu’à une <u>profondeur donnée</u>, et on <u>évalue le positions à la frontière du sous-arbre</u>

donc:

- On limite la profondeur d’exploration.
- On évalue les positions via une fonction `h`.

**Exemple : le taquin (jeu du 15)**

![Sans titre.jpg](Sans_titre.jpg)

Le taquin est un jeu de puzzle où 15 tuiles numérotées sont placées dans une grille 4x4, avec un espace vide. Le joueur peut déplacer les tuiles adjacentes à l'espace vide pour reconstituer l'ordre numérique. Ce jeu classique nécessite une stratégie de résolution pour minimiser le nombre de mouvements.

- `h(p)` = somme des distances de Manhattan de chaque pièce à sa place.

---

## Algorithme MinMax (Exemple d’application de MinMax)

### Le cadre

Deux joueurs `J` (joueur) et `O` (opposant), jouant à tour de rôle, sur un ensemble de positions de jeu `P`

### Les données

- Une fonction heuristique `h : P → Z`, qui évalue les positions du jeu du point de vue de J: si <u>h(p1) < h(p2)</u>, alors la position p2 est meilleur que la position p1, pour J.
- La profondeur d’exploration de l’arbre de jeu: un entier a

### L’algorithme

- Construire l’arbre de jeu jusqu’à profondeur `a`.
- Évaluer les feuilles avec `h`.
- Remonter :
    - Si c’est à l’adversaire → choisir le **minimum**.
    - Si c’est au joueur → choisir le **maximum**.

![image.png](image%202.png)

### Exemple sur le morpion

- La fonction d’évaluation `h(p)` calcule les chances de victoire :
    - `100` si le joueur `J` gagne.
    - `100` si le joueur `J` perd.
    - `0` en cas de match nul.
    - Sinon : `nb_chances(J) - nb_chances(O)` (différence entre le nombre de lignes, colonnes ou diagonales encore jouables pour chacun).

👉 Exemple :

- Si `J` a deux possibilités de victoire ouvertes et `O` seulement une, alors `h(p) = 1`.
- Cela permet à l’algorithme MinMax d’orienter les choix.

### Implémentation en Prolog MinMax

L’algorithme repose sur quatre prédicats essentiels :

- `move/2` : génère les coups possibles à partir d’une position.
- `finale/1` : teste si la position est terminale (fin de partie).
- `h/2` : évalue une position via une fonction heuristique.
- `minmax/4` : applique récursivement l’algorithme MinMax.

---

### Schéma du prédicat `minmax/4`

```prolog
% Cas d’arrêt : profondeur nulle ou position finale
minmax(Pos, Prof, _, Val) :-
    Prof =< 0 ;
    finale(Pos),
    h(Pos, Val).

% Cas général : explorer tous les coups possibles
minmax(Pos, Prof, Joueur, Val) :-
    Prof > 0,
    findall(Val1,
            (move(Pos, Pos1),
             Prof1 is Prof - 1,
             autre(Joueur, Adversaire),
             minmax(Pos1, Prof1, Adversaire, Val1)),
            Vals),
    select_val(Joueur, Vals, Val).

```

### Sélection de la meilleure valeur

```prolog
% Si c’est au joueur max de jouer → prendre le maximum
select_val(max, Vals, Val) :- max_list(Vals, Val).

% Si c’est au joueur min de jouer → prendre le minimum
select_val(min, Vals, Val) :- min_list(Vals, Val).

```

👉 Ce schéma peut être appliqué au morpion :

- `Pos` représente la grille courante.
- `move/2` génère toutes les grilles avec un nouveau coup.
- `h/2` donne une estimation de la grille (victoire, défaite, nul, ou score intermédiaire).

---

## CM6

[cours6.pdf](cours6.pdf)

# TD

## TD1

[td1.pdf](td1.pdf)

---

```prolog
fact(0,1).
fact(N,R):-N>0, M is N-1, fact(M,T), R is N*T.

% fact fait la factorielle d'un nombre ou verifie qu'un nombre est la factorielle d'un autre
% fact(5,120). % Vrai
% fact(3,7). % Faux
% fact(6,X). % X = 720
% fact(10,X). % X = 3628800
% fact(X,1). % X = 0 ;
% fact(X,6). % X = 3 ;
% fact(X,Y). % X = 4, Y = 24 ;

homme(socrate).
% Socrate est un homme

mortel(X) :- homme(X).
% Tout homme est mortel

animal(X) :- chien(X).
% Tout chien est un animal

ornithorynque(X) :- mammifere(X), ovipare(X), amphibie(X).
% Tout ornithorynque est un mammifere, ovipare et amphibie

aime(adam,pomme).
aime(clara,carottes).
aime(olivier,orange).
fruit(pomme).
fruit(orange).
legume(carottes).
bonne_sante(X) :- aime(X,Y), fruit(Y).

% 2. Quelle est la requête pour savoir qui est en bonne santé ?
% bonne_sante(X).

% 3. Quelle est la requête pour “Qui aime les pommes ?” ?
% aime(X,pomme).

% 4. Comment savoir les fruits que connaît le programme ?
% fruit(X).

% 5. Donnez l’arbre de dérivation pour la requête “Qui est en bonne santé ?”.
% [trace]  ?- bonne_sante(X).
%    Call: (12) bonne_sante(_70334) ? creep
%    Call: (13) aime(_70334, _71624) ? creep
%    Exit: (13) aime(adam, pomme) ? creep
%    Call: (13) fruit(pomme) ? creep
%    Exit: (13) fruit(pomme) ? creep
%    Exit: (12) bonne_sante(adam) ? creep
% X = adam ;
%    Redo: (13) aime(_70334, _71624) ? creep
%    Exit: (13) aime(clara, carottes) ? creep
%    Call: (13) fruit(carottes) ? creep
%    Fail: (13) fruit(carottes) ? creep
%    Redo: (13) aime(_70334, _71624) ? creep
%    Exit: (13) aime(olivier, orange) ? creep
%    Call: (13) fruit(orange) ? creep
%    Exit: (13) fruit(orange) ? creep
%    Exit: (12) bonne_sante(olivier) ? creep
% X = olivier.

%bio(nom,sexe,annee_naissance,annee_mort,pere,mere).
bio(louis13, h, 1601, 1643, henri4, marie_medicis).
bio(elisabeth_france, f, 1603, 1644, henri4, marie_medicis).
bio(marie_therese_autriche,f, 1638, 1683, philippe4, elisabeth_france).
bio(louis14, h, 1638, 1715, louis13, anne_autriche).
bio(grand_dauphin, h, 1661, 1711, louis14, marie_therese_autriche).
bio(louis_bourbon, h, 1682, 1712, grand_dauphin, marie_anne_baviere).
bio(philippe5, h, 1683, 1746, grand_dauphin, marie_anne_baviere).
bio(louis15, h, 1710, 1774, louis_bourbon, marie_adelaide_savoie).
bio(louis_dauphin, h, 1729, 1765, louis15, marie_leczcynska).
bio(louis16, h, 1754, 1793, louis_dauphin, marie_josephe_saxe).
bio(louis18, h, 1755, 1824, louis_dauphin, marie_josephe_saxe).
bio(charles10, h, 1757, 1836, louis_dauphin, marie_josephe_saxe).
bio(clotilde, f, 1759, 1802, louis_dauphin, marie_josephe_saxe).
bio(louis17, h, 1785, 1795, louis16, marie_antoinette).
bio(philippe1, h, 1640, 1701, louis13, anne_autriche).
bio(philippe2, h, 1674, 1723, philippe1, charlotte_baviere).
bio(louis_orleans, h, 1703, 1752, philippe, francoise_marie_bourbon).
bio(louis_philippe, h,1725, 1785, louis_orleans, augusta_marie_bade).
bio(philippe_egalite, h, 1747, 1793, louis_philippe, louise_henriette_bourbon_conti).
bio(louis_philippe1, h, 1773, 1850, philippe_egalite,louise_marie_adelaide_bourbon).

% 1. Chercher les femmes mentionnées dans la base de données.
femme(X) :- bio(X,f,_,_,_,_).

% 2. Chercher les femmes mentionnées comme mères dans la base de données.
mere(X) :- bio(X,_,_,_,_,_), bio(_,_,_,_,_,X).

% 3. Chercher les personnages de la base nés entre 1750 et 1800.
vieux(X) :- bio(X,_,Y,_,_,_), Y>=1750, Y=<1800.

% 4. Chercher les enfants d’Henry 4 mentionnées comme mères dans la base de données.
enfant_henri4(X) :- bio(X,_,_,_,henri4,_), mere(X).

enfant(E,P) :- bio(E,_,_,_,P,_) ; bio(E,_,_,_,_,P).
ptenfant(P,GP) :- enfant(P,PA), enfant(PA,GP).
descendent(D,A) :- enfant(D,A) ; enfant(D,X), descendent(X,A).

% 1. Chercher les petites-filles d'Henry 4 mentionnées dans la base de données.
petite_fille_henri4(X) :- ptenfant(X,henri4), femme(X).

% 2. Chercher les descendents de Louis 14 mentionnés dans la base de données.
descendant_louis14(X) :- descendent(X,louis14).

% 3. Chercher les ascendents de Louis 17 mentionnés dans la base de données.
ascendant_louis17(X) :- descendent(louis17,X).

transform(z, 0).
transform(s(X), Y) :- transform(X, Y1),Y is Y1 + 1.

somme(z, Y, Y).
somme(s(X), Y, s(Z)) :- somme(X, Y, Z).

produit(z, _, z). 
produit(s(X), Y, Z) :- produit(X, Y, Z1), somme(Y, Z1, Z).

puissance(_, z, s(z)).  
puissance(X, s(Y), Z) :- puissance(X, Y, Z1), produit(X, Z1, Z).
```

## TD3

[td3.pdf](td3.pdf)

---

```prolog
ue(plc,6,1). /*Programmation Logique et par Contraintes */
ue(cc,6,1). /*Calculabilité et complexité */
ue(alg,6,1). /*Algorithmique*/
ue(res,6,1). /*Protocoles réseaux*/
ue(xml,6,1). /*Formats de documents et XML*/
ue(ca,6,1). /*Circuits et architecture */
ue(int,3,1). /*Interprétation des programmes*/
ue(ia,6,1). /*Introduction à l’Intelligence Artificielle et à la théorie des jeux*/
ue(pf,6,1). /*Programmation Fonctionnelle Avancée */
ue(po,6,1). /*Langages à objets avancés*/
ue(tg,3,1). /*Théorie des graphes*/
ue(pcm,6,1). /*Programmation des composantes mobiles*/
ue(ig,6,1). /*Infographie */
ue(an1,3,1). /* Anglais */
ue(an2,3,2). /* Anglais */
ue(ill,6,2). /*Introduction aux Logiciels Libres */
ue(tpc,6,2). /*Théorie et pratique de la concurrence */
ue(bd,6,2). /*Bases de données avancées */
ue(sem,6,2). /*Sémantique */
ue(ntw,3,2). /*Nouvelles tendances du web */
ue(alga,6,2). /*Algorithmique Avancée */
ue(auta,6,2). /*Automates Avancés */
ue(comp,6,2). /*Compilation */
ue(di,3,2). /*Droit de l’Informatique */
ue(gl,6,2). /*Génie Logiciel */
ue(ps,6,2). /*Programmation système avancée */
ue(intg,6,2). /*Interfaces graphiques */
ue(pao,6,2). /*Preuves Assistées par Ordinateurs */
ue(te,6,2). /*Technologies émergentes */
ue(tece,3,2). /*Techniques d’expression */
ue(se,6,2). /*Stage*/
ue(pp,6,2). /*Projet de Programmation*/
ue(tr,6,2). /*Travaux de recherche encadrés */

/*Langages et Prog.*/
parcours(lp,
[int], /*OBL*/
[plc,pf,po,gl], /* MAJ*/
[cc,alg,xml,ca,pcm,ill,tpc,bd,sem,ntw,comp,di,ps,intg,pao,te,tece,se,pp]). /*SUG*/
/*Information et Mobilité: Prog., Algo. pour Internet, Répartition et Systèmes */
parcours(impairs,
[], /*OBL*/
[alg,res,bd,ps], /* MAJ*/
[cc,xml,ca,int,pf,po,tg,pcm,ig,ill,tpc,ntw,alga,comp,di,gl,intg,te,tece,se,pp]). /*SUG*/
/*Info. Recherche */
parcours(ir,
[cc,alg,int,tr], /*OBL*/
[], /* MAJ*/
[plc,ia,pf,tg,ig,tpc,sem,alga,auta,comp,pao]). /*SUG*/

anglais([an1|L]):-anglais2(L).
anglais([an2|L]):-anglais2(L).
anglais([X|L]):-X\==an1,X\==an2,anglais(L).

anglais2([]).
anglais2([X|L]):-X\==an1,X\==an2,anglais2(L).
%test : anglais([an1,plc,an2]).

fin_etudes([se|_]) :- true. 
fin_etudes([tr|_]) :- true. 
fin_etudes([se|_]) :- true. 
fin_etudes([_|L]) :- fin_etudes(L). 
%test: fin_etudes([plc,ca,se]).

ects_sem(_,[],0).
ects_sem(X,[H|L],N) :- ue(H,E,X),ects_sem(X,L,N1),N is N1+E,!.
ects_sem(X,[H|L],N) :- ue(H,_,A), A \= X, ects_sem(X,L,N).
%test: ects_sem(1,[plc,ca,se],N).

coherent(L):- anglais(L), fin_etudes(L), ects_sem(1,L,N1), N1>=30,ects_sem(2,L,N2),N2>=30.
%test: coherent([an1,plc,cc,alg,res,xml,se,ill,tpc,bd,sem,ntw,comp,di,ps,intg,pao,te,tece]).

inclus([],_).
inclus([H|T],L2):- dedans(H,L2), inclus(T,L2).

dedans(H,[X|Y]):-  (H == X) ; dedans(H,Y).
%test: inclus([plc,cc,alg],[plc,ca,cc,alg,res]).

union([],[],[]).
union([A|B],L2,[A|L3]) :- union(B,L2,L3).
union([],[A|B],[A|L3]) :- union([],B,L3).
%test: union([plc,cc,alg],[ca,res,xml],L).

inter([],_,[]).
inter([C|G],T,[C|P]):- member(C,T),inter(G,T,P).
inter([C|G],T,R):- not(member(C,T)),inter(G,T,R).
%test: inter([plc,cc,alg],[ca,res,cc,xml],L).

compte([],0).
compte(L,N) :- ects_sem(1,L,N1),ects_sem(2,L,N2), N is N1+N2. 
%test: compte([plc,cc,alg,res,xml,se],N).

inclus3(L1, L2) :- aux(L1, L2, 3).
aux(_, _, 0).
aux([H|T], L2, N) :- dedans(H, L2), N1 is N - 1, aux(T, L2, N1).
%test: inclus3([plc,cc,alg,res],[plc,ca,cc,alg,res,xml]). 

en_accord(L,P) :- 
    parcours(P,Obl,Maj,Sug), 
    inclus(Obl,L), 
    (P == ir -> true ; inclus3(Maj,L)),
    compte(L,N), 
    N>=42.
%test: en_accord([int,plc,ill,tpc,bd,sem,ntw,comp,di,ps,intg,pao,te,tece,se,pp,pf,po],lp).

acceptable(L) :- coherent(L), (en_accord(L,lp); en_accord(L,impairs); en_accord(L,ir)).
%test: acceptable([an1,plc,cc,alg,res,xml,se,ill,tpc,bd,sem,ntw,comp,di,ps,intg,pao,te,tece]).
```

## TD5

[td5.pdf](td5.pdf)

---

```prolog
move([X|T],[P|T]) :- X>0,P is X-1.
move([H|X],[H|Y]) :- move(X,Y).
move([X|T],[Y|T]) :- P is X-1, P>0,move([P|T],[Y|T]).

gagne(L):-move(L,G), not(gagne(G)),!.

dec2bin_inv(0,[0]):-!.
dec2bin_inv(1,[1]):-!.
dec2bin_inv(N,[X|L]):-X is N mod 2, K is N//2, dec2bin_inv(K,L).

somme_xor([],L,L).
somme_xor(L,[],L).
somme_xor([X|L],[X|G],[0|R]):-!,somme_xor(L,G,R).
somme_xor([_|L],[_|G],[1|R]):-somme_xor(L,G,R).

somme_xor_iteree([],[]).
somme_xor_iteree([L],L).
somme_xor_iteree([L1,L2|L],R):-somme_xor(L1,L2,U),somme_xor_iteree(L,T),
somme_xor(U,T,R).

bin_inv2dec([],0).
bin_inv2dec([X|L],R):- bin_inv2dec(L,T), R is X + 2*T.

convert([],[]).
convert([N|L],[X|R]):-dec2bin_inv(N,X),convert(L,R).

somme_nim(L,R):-convert(L,B),somme_xor_iteree(B,C),bin_inv2dec(C,R).

gagne_bis(L):-somme_nim(L,R), R>0.

/* l interface minimale */

montre_ligne(0):-nl.
montre_ligne(N):-N>0,write('|'),M is N-1,montre_ligne(M).

montreblanc(3):-write('   ').
montreblanc(2):-write('  ').
montreblanc(1):-write(' ').

montre_pos1([]):-!.
montre_pos1([X|L]):-
montre_ligne(X), montre_pos1(L).

montre_pos(L):-write('\n'),montre_pos1(L),write('\n').

bouge(X,Y):-write('de quelle rangée?'),nl,read(X),
            write('combien?'),nl,read(Y).

/* change(Current,Rangee,Combien,Result)*/

change([],[]).
change([X|L],1,N,[Y|L]):-Y is X-N.
change([X|L],M,N,[X|G]):- M>1, P is M-1, change(L,P,N,G).

verifie(L,X,Y,Z):-change(L,X,Y,Z),move(L,Z).

/* choix du prochain coup par le programme */
   
    prochain(L,N):- move(L,N),not(gagne_bis(N)),!. 
    prochain(L,N):-move(L,N),!.

/* test de pos finale */

somma([],0).
somma([M|L],N):-somma(L,K),N is K+M.

finale(L):-somma(L,N), N=0.

jeu(L):-
montre_pos(L), 
(finale(L)->(nl,write('je gagne'),nl,!);bouge(X,Y)),
verifie(L,X,Y,Z),
montre_pos(Z), 
(finale(Z)->(nl,write('tu gagnes\n'),nl,!); prochain(Z,Next)),
write('\na moi\n'),
jeu(Next).
```

## TD2

[td2.pdf](td2.pdf)

---

```prolog
/* exo 1*/ 

concat([],L,L).
concat([X|L],L1,[X|L2]) :-
      concat(L,L1,L2).

dernier1(X,L) :- concat(_,[X],L).

dernier2(X,[X]).
dernier2(X,[_|L]) :- dernier2(X,L).

longueurpaire([]).
longueurpaire([_|L]) :- longueurimpaire(L).
longueurimpaire([_|L]) :- longueurpaire(L).

renverse1([],[]).
renverse1([X|L],L1) :-
         renverse1(L,L2),
         concat(L2,[X],L1).

/* exo 2 */

insert(X,[],[X]).
insert(X,[Y|R],[X,Y|R]):-X=<Y.
insert(X,[Y|R],[Y|N]):-X>Y, insert(X,R,N).

tri([],[]).
tri([X|L],R):-tri(L,R1),insert(X,R1,R).

trie([]).
trie([X]).
trie([X,Y|L]):-X=<Y,trie([Y|L]).

/* exo 3 */ 
retire(A,[A|L],L).
retire(A,[B|L],[B|H]):-A\==B,retire(A,L,H).

injection([],_,[]).

injection([A|L],H,F):-
member(B,H),
retire(B,H,H1),
injection(L,H1,F1),
F=[(A,B)|F1].

/* exo 4 */ 

afficher(0) :- write(0).
afficher(N) :- N>0, M is N-1,afficher(M),nl,write(N).

/* exo 5*/ 

boucle:- write('choisir un entier'),
         nl,
         read(X),
         test(X).

test(0):-!.
test(_):-boucle.

/* exo 6 */ 

/* a(n,m) reussit si m est la somme des entiers naturels jusqu'a n*/
/* cas particulier: pour n= 5 on a m= 15 */

/* b(n,m) reussit si m est la somme des n premier nombres impairs*/
/* autrement dit, si m=n^2*/
/* cas particulier: pour n= 9 on a m= 81 */

/* c(n,m) reussit si m est 2^n*/
/* cas particulier: pour n= 7 on a m= 128 */

/* d(n,m,l) reussit si l=n^m*/
/* cas particulier: pour n= 5, m=3  on a l=125*/

```

## TD4

[td4.pdf](td4.pdf)

---

```prolog
concat([],L,L).
concat([A|G],L,[A|R]):-concat(G,L,R).

genere(0,[]):-!.
genere(N,[N|L]):-M is N-1, genere(M,L).

perm([],[]).
perm([X|L],Z):-perm(L,W),insertion(X,W,Z).

insertion(X,L,[X|L]).
insertion(X,[Y|L],[Y|G]):-insertion(X,L,G).

nombremagique(N,M):-M is (N*(N*N+1))//2.

nth([H|_],1,H).
nth([_|L],N,R):-N>0,P is N-1, nth(L,P,R).

accumuler(_,_,_,0,0).
accumuler(L,N,M,P,R):-P>0, S is P-1, nth(L,N,X), 
Next is N+M, accumuler(L,Next,M,S,T), R is T+X.

sommeligne(L,N,I,R):- Init is N*(I-1)+1,accumuler(L, Init, 1, N, R).

sommecolonne(L,N,I,R):-  accumuler(L, I, N, N, R).

testlignes(L,N,V):-auxlignes(L,N,V,1).
auxlignes(_,N,_,K):-K=:=N+1,!.
auxlignes(L,N,V,K):-sommeligne(L,N,K,V), S is K+1,auxlignes(L,N,V,S).

testcolonnes(L,N,V):-auxcolonnes(L,N,V,1).
auxcolonnes(_,N,_,K):-K=:=N+1,!.
auxcolonnes(L,N,V,K):-sommecolonne(L,N,K,V), S is K+1,auxcolonnes(L,N,V,S).

diago(L,N,R):-S is N+1, accumuler(L,1,S,N,R).

adiago(L,N,R):-S is N-1, accumuler(L,N,S,N,R).

carremagique(N,L1):-P is N*N, nombremagique(N,M),genere(P,L),perm(L,L1),
testlignes(L1,N,M),testcolonnes(L1,N,M),diago(L1,N,M),adiago(L1,N,M).
```

## TD6

[td6.pdf](td6.pdf)

---

```prolog

/*Voici une solution du morpion avec: */
/*-representation des positions par une liste de 9 max, min ou  f */
/*-fonction h triviale (1 si max a gagn�, -1 si min a gagn�, 0 sinon).*/
/* les cases libres sont marquees "f"   */
/* move (Pos1, Joueur, Pos2) */

move([f|L],J,[J|L]).
move([K|L],J,[K|G]):-move(L,J,G).

/*finale(Pos,Joueur)*/

finale([A,B,C,D,E,F,G,H,I],J):-
A=B,B=C,C\==f,C=J,!;
D=E,E=F,F\==f,F=J,!;
G=H,H=I,I\==f,I=J,!;
A=D,D=G,G\==f,G=J,!;
B=E,E=H,H\==f,H=J,!;
C=F,F=I,I\==f,I=J,!;
A=E,E=I,I\==f,I=J,!;
C=E,E=G,G\==f,G=J,!;
not(move([A,B,C,D,E,F,G,H,I],_,_)),J=nul.

/*h(Pos,Val)*/

h(P,1):-finale(P,max),!.
h(P,-1):-finale(P,min),!.
h(_,0).

/*minimax(Joueur,Position,Valeur,NouvellePosition,Hauteur_de_recherche)*/

/* si Position est finale, on s arrete et Valeur est hfinale de Position*/
/* sinon si Hauteur est 0 on evalue avec h */
/* sinon on descend dans l arbre de jeu... */

minimax(_,P,V,_,H):-((finale(P,_),!);H=0),h(P,V).

minimax(max,P,V,Next,H):- setof(X,move(P,max,X),Fils), H1 is H-1,
mapminimax(min,Fils,Valeurs,H1), maximum(Valeurs,c(Next,V)).

minimax(min,P,V,Next,H):- setof(X,move(P,min,X),Fils), H1 is H-1,
mapminimax(max,Fils,Valeurs,H1), minimum(Valeurs,c(Next,V)).

mapminimax(_,[],[],_).
mapminimax(J,[P|L],[c(P,V)|G],H):- minimax(J,P,V,_,H), mapminimax(J,L,G,H).

maximum([X],X).
maximum([c(P,X)|L],c(S,M)):-maximum(L,c(Q,N)),max(X,N,M),(M=:=X -> S=P; S=Q).

minimum([X],X).
minimum([c(P,X)|L],c(S,M)):-minimum(L,c(Q,N)),min(X,N,M),(M=:=X -> S=P; S=Q).

/* affichage d une position*/

imprime(max):-write('o').
imprime(min):-write('x').
imprime(f):-write(' ').

imprime([A,B,C,D,E,F,G,H,I]):- nl,write('Nouvelle position'),nl,write('-------'),nl,
write('|'),imprime(A),write('|'),imprime(B),write('|'),imprime(C),write('|'),nl,
           write('-------'),nl,
write('|'),imprime(D),write('|'),imprime(E),write('|'),imprime(F),write('|'),nl,
           write('-------'),nl,
write('|'),imprime(G),write('|'),imprime(H),write('|'),imprime(I),write('|'),nl,
           write('-------'),nl.

/* le prédicat jeu(Niveau,Joueur) : l utilisateur joue contre la machine */
/* qui implement minimax a niveau de profondeur  Niveau; si Joueur=min*/
/* l utilisateur commence , si Joueur= max la machine*/

jeu(Niveau,max):-jeu_aux([f,f,f,f,f,f,f,f,f],Niveau). 
jeu(Niveau,min):-imprime([f,f,f,f,f,f,f,f,f]),
write('a vous: entrer un indice de case libre, suivi de point'),nl,
utilisateur_joue([f,f,f,f,f,f,f,f,f],N),imprime(N),  write('retour chariot pour continuer'),nl,
get_char(_), jeu_aux(N,Niveau).

jeu_aux(Pos,Niv):-minimax(max,Pos,_,Next,Niv),imprime(Next),
            (finale(Next,K) -> 
            (K=nul-> (write('match nul'),nl);
            (write('je gagne'),nl)) ;
            write('a vous: entrer un indice de case libre, suivi de point'),nl,
            utilisateur_joue(Next,N),
            imprime(N),
            (finale(N,K) -> 
            (K=nul-> (write('match nul'),nl);
            (write(' tu gagnes'),nl)); 
            write('retour chariot pour continuer'),nl,
            get_char(_), jeu_aux(N,Niv))).

utilisateur_joue(P,N):- read(X), (test(1,P,N,X) -> !; 
(write('entrer un indice de case libre, suivi de point'),nl,utilisateur_joue(P,N))).
test(10,_,_,_).
test(M,[f|L],[min|J],M):-S is M+1, test(S,L,J,M).
test(M,[X|L],[X|J],N):- M=\= N , S is M+1, test(S,L,J,N).

```

---

# Deuxième partie

<u>[***https://www.liafa.jussieu.fr/~haberm/cours/clp/index.html***](https://www.liafa.jussieu.fr/~haberm/cours/clp/index.html)</u>

# Cours

## CM1

[cours1.pdf](cours1%201.pdf)

---

## CM2

[cours2.pdf](cours2%201.pdf)

---

## CM3

[cours3.pdf](cours3%201.pdf)

---

## CM4

---

## CM5

[cours5.pdf](cours5%201.pdf)

---

## CM6

[cours6.pdf](cours6%201.pdf)

---

# TD

## TD1

[TP1.pdf](TP1.pdf)

---

credit.pl:

```prolog
:- lib(clpr).

credit(Totale,Temps,_,_,Reste) :-
  {Temps = 0, Reste = Totale}.

credit(Totale,Temps,Taux,Montant,Reste) :-
  {Temps >= 1, NTotale = Totale + Totale*Taux - Montant, NTemps = Temps - 1}, 
   credit(NTotale,NTemps,Taux,Montant,Reste).

%question1:  le programme calcule le reste d'un credit apres un certain temps

%question2: 
% - pour credit(1000,10,0.10,150,Reste).
%   - avec clpq, Reste = 93579143700136632931982161332417963260218776503330817239897070143228098048389032829930553097151088925838799922414296512453423998514958345934967322477526199640232117925 / 460688772561223309599799143187044542348256984914116263229517370635452168260760357920669766257038423772151901248872539660616526444082616288154471954520592778765795328
%   - sans clpq, Reste = 203.12876995000016

%question3: credit(Montant,120,0.10,150,0). 
% Montant = 1499.9838203530762

%question4:
% Pour calculer le coût global d'un crédit d'un million d'euros à 7%
% Il faut trouver le nombre de mensualités nécessaires pour rembourser
% Exemple: credit(1000000, Temps, 0.07, Montant, 0) puis calculer Temps * Montant - 1000000
% Requête: credit(1000000, Temps, 0.07, 50000, 0), {CoutGlobal = Temps * 50000 - 1000000}.

%question5: credit(Montant, X, 0.10, 150, 0).
% Montant converge vers 1500
```

ex2_3.pl:

```prolog
:- lib(clpr).

%Exercice2

flot(A_avant, B_avant, C_avant, A_apres, B_apres, C_apres, N) :- 
    { N=0, A_apres = A_avant, B_apres = B_avant, C_apres = C_avant }.

flot(A_avant, B_avant, C_avant, A_apres, B_apres, C_apres, N) :- 
    {  
        A1 = 0.04  * C_avant + 0.93 * A_avant,
        B1 = 0.07 * A_avant + 0.03 * C_avant + 0.95 * B_avant,
        C1 = 0.05 * B_avant + 0.93 * C_avant,
        N >= 1,
        N1 = N - 1 
    }, 
    flot(A1, B1, C1, A_apres, B_apres, C_apres, N1).

%question2: flot(100,100,100,A,B,C,100).
% A = 47.553373438604432
% B = 108.68042262033968
% C = 80.37599046431032

%question3: flot(100,100,100,A,B,C,N).
% on converge:
% A = 57.692314061803117
% B = 141.34614958406704
% C = 100.96153635413032
% N = 160.0

%Exercice3

flot(A_avant, B_avant, C_avant, A_apres, B_apres, C_apres, N) :- 
    { N=0, A_apres = A_avant, B_apres = B_avant, C_apres = C_avant }.

flot(A_avant, B_avant, C_avant, A_apres, B_apres, C_apres, N) :- 
    {  
        A1 = 0.04  * C_avant + 0.93 * A_avant,
        B1 = 0.07 * A_avant + 0.03 * C_avant + 0.95 * B_avant,
        C1 = 0.05 * B_avant + 0.93 * C_avant,
        N >= 1,
        N1 = N - 1 
    }, 
    flot(A1, B1, C1, A_apres, B_apres, C_apres, N1).

%question2: flot(100,100,100,A,B,C,100).
% A = 47.553373438604432
% B = 108.68042262033968
% C = 80.37599046431032

%question3: flot(100,100,100,A,B,C,N).
% on converge:
% A = 57.692314061803117
% B = 141.34614958406704
% C = 100.96153635413032
% N = 160.0
```

## TD3

[TP3.pdf](TP3.pdf)

---

moneycanvas.pl:

```prolog
:- lib(ic).

sendmore(L):-
    L = [S,E,N,D,M,O,R,Y],
    L :: [0..9],
    
    alldifferent(L),
    M #> 0, S #> 0, 
    (S * 1000 + E * 100 + N * 10 + D) + ( M * 1000 + O * 100 + R * 10 + E) #= M * 10000 + O * 1000 + N * 100 + E * 10 + Y,
    labeling(L),
  
    printf('    %d %d %d %d %n',[S,E,N,D]),
    printf('    %d %d %d %d %n',[M,O,R,E]),
    printf('-----------%n',[]),
    printf('= %d %d %d %d %d %n',[M,O,N,E,Y]).

```

sudokuex.pl:

```prolog

% predicats auxiliares pour afficher la grille
displayline(L) :- printf('|%d %d %d|%d %d %d|%d %d %d|%n',L).
displayseperator :- printf('+-----+-----+-----+%n',[]).

exemple(
	[(1,3,9), (1,6,1), (1,7,6), (1,8,2),
	(2,1,5), (2,2,7), (2,5,2), (2,6,8), (2,8,3),
	(3,1,3), (3,4,7), (3,9,4),
	(4,1,8), (4,2,9), (4,5,7), (4,7,4),
	(5,2,6), (5,4,5), (5,6,3), (5,8,9),
	(6,3,1), (6,5,9), (6,8,7), (6,9,6),
	(7,1,6), (7,6,7), (7,9,8),
	(8,2,4), (8,4,1), (8,5,3), (8,8,6), (8,9,5),
	(9,2,2), (9,3,7), (9,4,6), (9,7,9)]).

exemple2([(1,8,6),
          (2,3,3),(2,4,5),(2,6,4),
          (3,1,2),
          (3,2,8),(3,4,9),(3,9,5),
          (4,3,8),(4,4,1),(4,6,7),(4,8,5),
          (5,2,9),(5,3,7),(5,5,2),
          (6,3,2),(6,4,4),(6,6,9),(6,8,1),
          (7,1,5),(7,2,7),(7,4,8),(7,9,4),
          (8,3,9),(8,4,7),(8,6,1),
          (9,8,8)]).
```

nonogramme.pl:

```prolog
% Quelques exemples de nonogrammes

% nonogramme(10,7,[[5],[1,1,1],[5],[1],[5],[1,1,2],[1],[5],[1,1],[2,2]],[[1],[3,2,3],[1,1,1,1],[8],[1,1,1,1],[3,2,3],[1,1]]).

% nonogramme(30,25,[[11,10],[11,9],[11,8],[3,7],[3,6],[3,5],[2,4],[1,1,3],[2,8,2],[3,8,1],[3,8],[3,3],[2],[1,5],[2,4],[3,3],[3],[3],[8,3],[8,3],[1,8,5],[2,5],[3,1,1,3],[4,2,2],[5,3,3],[6,2,2],[7,7,1],[8,9,1],[9,3,2],[10,3,3]],[[3,10],[3,9],[3,8],[3,7],[6,5,6],[7,4,5],[8,3,4],[3,3],[3,4,8,2],[3,5,7,1],[3,6,6],[3,2,3],[3,3,3],[3,3,3],[3,3,3,3],[1,3,3,6],[2,8],[3,2,2,2],[4,5,2],[5,4,2],[6,5,2],[7,5,2],[8,4,3],[9,3,2],[10,1,1]]).

% nonogramme(30,30,[[4,1,1,5],[3,1,3,1,1,2,2],[2,2,3,2,2,1,2],[2,1,2,1,1,1],[1,1,4,1,1,1],[1,1,9,1,1],[14,2,2],[16,2,2],[18,5],[5,12],[4,6,5],[5,2,2,5,5],[6,3,13],[2,8,9,3],[1,4,9,1],[1,2,7,2],[1,1,2,2,5,2],[2,1,2,2,2,8],[1,3,2,6],[2,1,1,3,6],[3,4,10,4],[2,9,2,2],[2,2,6,2,1],[2,3,7,2,1],[3,14,1,1,1],[3,6,4],[3,6,1],[4,6,2],[4,8,2],[5,15]],[[3],[2,7,6],[2,5,4,8],[1,5,11],[1,7,2,3],[8,1],[8,3,1],[3,3,2,4,2],[1,4,2,2,1,1,1],[2,4,2,2,3,2],[3,7,2,2,1,1],[13,1,1],[11,1],[7,5,1,1],[2,5,7,2,2],[1,5,2,3,2,4],[1,5,2,2,10],[2,12,10],[10,11],[23],[22],[5,14,2,2],[2,2,10,2,1],[2,2,9,2,1],[1,1,3,2,2,1],[1,1,2,1,2,2,3],[1,1,1,2,2,1,5],[2,2,2,3,2,1,2,1],[2,2,4,2,1],[5,2,4]]).

% nonogramme(4,4,[[2],[1],[2],[2,1]],[[1],[1,2],[3],[1]]).
```

## TD5

[td5.pdf](td5%201.pdf)

---

## TD2

[TP2.pdf](TP2.pdf)

---

[Programmation logique par contrainte.pdf](Programmation_logique_par_contrainte.pdf)

ex3.pl:

```prolog
:- lib(clpr).

troislignes([_,_],[_,_],[_,_]).
troislignes([_,X2,X3|Y1],[A1,A2,A3|Y2],[_,C2,C3|Y3]) :- 
    { A2 = (X2 + C2 + A1 + A3) / 4 },
    troislignes([X2,X3|Y1],[A2,A3|Y2],[C2,C3|Y3]).

matrice([_,_]).
matrice([L1,L2,L3|Ls]) :-
    troislignes(L1,L2,L3),
    matrice([L2,L3|Ls]).

% troislignes([10,10,10],[10,X,10],[10,10,10]).

% M = [[100,100,100,100,100,100,100],[ 0, _, _, _, _, _, 0],[ 0, _, _, _, _, _, 0],[ 0, _, _, _, _, _, 0],[ 0, _, _, _, _, _, 0],[ 0, 0, 0, 0, 0, 0, 0]], matrice(M).
```

## TD4

il y a rien 

---

## TD6

[TP6.pdf](TP6.pdf)

---

---

# Examen

### **ANNÉE**

### **SUJET**

### **CORRECTION**

---

2020

[exam20.pdf](exam20.pdf)

[examcorrige20.pdf](examcorrige20.pdf)

---

2015

[examen15.pdf](examen15.pdf)

[examen15corrige.pdf](examen15corrige.pdf)

[straights.pl](straights.pl)

[exo2.pl](exo2.pl)

[exo4.pl](exo4.pl)

---

2013

[exam.pdf](exam.pdf)

[examcorrige.pdf](examcorrige.pdf)

---

2012

[examjan12.pdf](examjan12.pdf)

[examjan12corr.pdf](examjan12corr.pdf)

---

2011

[exam11.pdf](exam11.pdf)

[emploispec.pl](emploispec.pl)

[emploi.pl](emploi.pl)

[inshispec.pl](inshispec.pl)

[inshi.pl](inshi.pl)

---

# **Partiel**

### **ANNÉE**

### **SUJET**

### **CORRECTION**

---

2025

[partiel_2025.pdf](partiel_2025.pdf)

[corrige.txt](corrige.txt)

---

2024

[exam_nov_24.pdf](exam_nov_24.pdf)

[exam_sol_nov_24.txt](exam_sol_nov_22.txt)

---

2023

---

2022

[exam_nov_22.pdf](exam_nov_22.pdf)

---

2021

[exam_nov_21.pdf](exam_nov_21.pdf)

[exam_sol_nov_21.txt](exam_sol_nov_21.txt)

---

2020

[exam_nov_20.pdf](exam_nov_20.pdf)

[exam_sol_nov_20.txt](exam_sol_nov_20.txt)

---

2019

[exam_nov_19.pdf](exam_nov_19.pdf)

[exam_sol_nov_19.txt](exam_sol_nov_19.txt)

---

2018

[exam_nov_18.pdf](exam_nov_18.pdf)

[exam_sol_nov_18.txt](exam_sol_nov_18.txt)

---

2017

[exam_nov_17.pdf](exam_nov_17.pdf)

[exam_sol_nov_17.txt](exam_sol_nov_17.txt)

---

2016

[exam_nov_16.pdf](exam_nov_16.pdf)

[exam_sol_nov_16.txt](exam_sol_nov_16.txt)

---

2015

[exam_nov_15.pdf](exam_nov_15.pdf)

[exam_sol_nov_15.txt](exam_sol_nov_15.txt)

---

2014

[exam_nov_14.pdf](exam_nov_14.pdf)

[exam_sol_nov_14.txt](exam_sol_nov_14.txt)

---

2013

[exam_nov_13.pdf](exam_nov_13.pdf)

[exam_sol_nov_13.txt](exam_sol_nov_13.txt)

---

2012

[exam_nov_12.pdf](exam_nov_12.pdf)

[exam_sol_nov_12.txt](exam_sol_nov_12.txt)

---

2011

[exam_juin_11.pdf](exam_juin_11.pdf)

[exam_nov_11.pdf](exam_nov_11.pdf)

[exam_sol_nov_11.txt](exam_sol_nov_11.txt)

---

2010

[exam_juin_10.pdf](exam_juin_10.pdf)

[exam_nov_10.pdf](exam_nov_10.pdf)

[exam_sol_juin_10.txt](exam_sol_juin_10.txt)

[exam_sol_nov_10.txt](exam_sol_nov_10.txt)

---

2009

[exam_juin_09.pdf](exam_juin_09.pdf)

[exam_nov_09.pdf](exam_nov_09.pdf)

[exam_sol_juin_09.txt](exam_sol_juin_09.txt)

[exam_sol_nov_09.txt](exam_sol_nov_09.txt)

---

2008

[exam_juin_08.pdf](exam_juin_08.pdf)

[exam_nov_08.pdf](exam_nov_08.pdf)

[exam_sol_juin_08.txt](exam_sol_juin_08.txt)

[exam_sol_nov_08.txt](exam_sol_nov_08.txt)

---

2007

[exam_sept_07.pdf](exam_sept_07.pdf)

[exam_nov_07.pdf](exam_nov_07.pdf)

[exam_sol_nov_07.txt](exam_sol_nov_07.txt)

[exam_sol_sept_07.txt](exam_sol_sept_07.txt)

---

2006

[exam_sept_06.pdf](exam_sept_06.pdf)

[exam_nov_06.pdf](exam_nov_06.pdf)

[exam_sol_nov_06.txt](exam_sol_nov_06.txt)

[exam_sol_sept_06.txt](exam_sol_sept_06.txt)

---

2005

[exam_sept_05.pdf](exam_sept_05.pdf)

[exam_nov_05.pdf](exam_nov_05.pdf)

[exam_sol_nov_05.txt](exam_sol_nov_05.txt)

[exam_sol_sept_05.txt](exam_sol_sept_05.txt)

---

2004

[exam_nov_04.pdf](exam_nov_04.pdf)

[exam_sol_nov_04.txt](exam_sol_nov_04.txt)

---

---

# Note

## Note de l’année 2024/2025

| Numéro | Partie 1 | Partie 2 | Note finale |
| --- | --- | --- | --- |
| 22007107 | 18 | 18 | 18 |
| 22128652 | 18 | 17.5 | 18 |
| 22012689 | 7 | 0 | 4 |
| 22003624 | 7 | 2 | 5 |
| 22106231 | 12 | 14 | 13 |
| 22006278 | 17 | 9.5 | 13 |
| 22414454 | 11 | 11.5 | 11 |
| 22001674 | 6 | 16 | 11 |
| 22314762 | ABI | ABI | ABI |
| 22420321 | 14 | 12 | 13 |
| 22107628 | 9 | 10.5 | 10 |
| 22422610 | 5 | 7.5 | 6 |
| 22303761 | 9 | 11 | 10 |
| 22420325 | ABI | ABI | ABI |
| 71809935 | 2 | 3 | 3 |
| 22101436 | 18 | 18.5 | 18 |
| 22409592 | 5 | 10 | 8 |
| 22100256 | 10 | 11.5 | 11 |
| 22102612 | 15 | 17.5 | 16 |
| 22101699 | 19 | 20 | 20 |
| 22009537 | 8 | 3.5 | 6 |
| 22100405 | 12 | 15.5 | 14 |
| 71707138 | 8 | 11 | 10 |
| 22409925 | 15 | 15.5 | 15 |
| 22100336 | 12 | 12.5 | 12 |
| 22007196 | 9 | 13 | 11 |
| 22115041 | 10 | 9.5 | 10 |
| 22100525 | 11 | 11 | 11 |
| 22109127 | 13 | 14 | 14 |
| 22104055 | 20 | 20 | 20 |
| MOYENNE | 11,42 | 12 | 11.8 |

## Note de l’année 2025/2026

| Numéro | Partie 1 | Partie 2 | Note finale |
| --- | --- | --- | --- |
| 22015142 | 7 | 13 | 10 |
| 22111822 | 18 | 14 | 16 |
| 22201225 | 7 | ABI | ABI |
| 22001016 | 12 | 7,5 | 10 |
| 71809935 | 10 | 6,5 | 8 |
| 22215583 | 12,5 | 16,5 | 15 |
| 22203254 | 8 | 7 | 8 |
| 22202353 | 12 | 10 | 11 |
| 22102229 | 10 | 10 | 10 |
| 22202274 | 11 | 11 | 11 |
| 22202631 | 14 | 15 | 15 |
| 22201369 | 9 | 14 | 12 |
| 22200959 | 8,5 | 13 | 11 |
| 22201669 | 12,5 | 8 | 10 |
| 22207483 | 13,5 | 13 | 13 |
| 22409592 | 15,5 | 9 | 12 |
| 22422610 | 13,5 | 14 | 14 |
| 22202010 | 14 | 11 | 13 |
| 22111003 | 11 | 11,5 | 11 |
| 22200601 | 13,5 | 14,5 | 14 |
| 22104824 | 12 | 6 | 9 |
| 22032541 | 10 | 12,5 | 11 |
| 22201557 | 11,5 | 13,5 | 13 |
| 22214830 | 6,5 | 9,5 | 8 |
| 22211216 | 15,5 | 10 | 13 |
| 22202681 | 14 | 14,5 | 14 |
| 22201629 | 16,5 | 19,5 | 18 |
| 22128696 | 16 | 10 | 13 |
| 22200887 | 11 | 9 | 10 |
| 22101790 | 7 | 12,5 | 10 |
| 71803119 | 8 | ABI | ABI |
| 22010976 | 13 | 14,5 | 14 |
| 22217418 | 13 | 13 | 13 |
| 22009537 | 2,5 | 0 | 1 |
| 22519954 | 8,5 | 11 | 10 |
| 22201346 | 11 | 12 | 12 |
| 22208805 | 10 | 9 | 10 |
| MOYENNE | 11,31 | 11,28 | 11,51 |
| MEDIANE | 11,5 | 11,5 | 11 |