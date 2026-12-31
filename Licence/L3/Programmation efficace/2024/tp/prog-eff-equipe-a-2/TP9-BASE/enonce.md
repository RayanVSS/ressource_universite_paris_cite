**L3 Informatique -- Programmation efficace**

## C'est la base !  

Camille a une dette. Pour présenter la chose sous un jour plus favorable, Camille souhaite écrire le montant `m` de cette dette dans une base "raisonnable". 
Qu'appelle-t-on une base raisonnable ? Une base qui permet d'abord d'exprimer le montant en le faisant apparaitre plus petit qu'en base 10. Mais Pour que le truc marche, il faut aussi que le codage du montant dans cette base n'utilise que des chiffres de 0 à 9, sinon le subterfuge se verra ! 
Et on ne veut pas non plus d'un montant trop faible, sinon là encore la manip risque de se voir (oubliez donc le "10" dans la base `m`). 
 
Bref, étant donné un entier `m` et un entier `k` (écrits en base 10), Camille souhaite trouver la base `b` qui permette de représenter `m` sous la forme d'une suite `s` de chiffres de 0 à 9, de manière à ce que cette représentation interprétée en base 10 soit la plus petite possible mais en restant quand même supérieure (ou égale) à `k`... 


Votre mission ? Aider Camille ! (quand c'est possible)

##### Entrée

Un fichier contenant deux entiers : `m` et `k`, avec 10 ≤ `m` ≤ 10^18 et 10 ≤ `k` ≤ `m`. 

##### Sortie

Écrire la base trouvée ou "impossible" s'il n'en existe pas. 

##### Exemples

Si Camille a une dette de 31€, et cherche une base pour que la dette  apparaisse plus petite tout en restant supérieure à 20... la solution est 15. 


Si Camille a une dette de 310€, et cherche une base pour que la dette  apparaisse plus petite tout en restant supérieure à 280... il n'y a pas de solution ! 

