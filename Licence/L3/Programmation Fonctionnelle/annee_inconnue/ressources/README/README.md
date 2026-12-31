# Introduction à la programmation fonctionnelle

**Attention, en 2023-2024 ce cours est assuré par Delia Kesner**, voir
[son site](https://www.irif.fr/~kesner/enseignement/master1/pf/).
Ce dépôt git contient d'**anciennes** ressources pédagogiques du cours de troisième
année de licence d'Informatique de l'Université de Paris (ex-Diderot) intitulé
"Programmation Fonctionnelle" (PF5).

## Objectifs du cours

Voir [OBJECTIFS.md](OBJECTIFS.md)

## Organisation du cours 2022-2023

- Le responsable du cours est Pierre Letouzey. 
- Les chargés de TP sont Giovanni Bernardi, Pierre Letouzey, Jean-Marie Madiot, Olivier Martinot et Vincent Padovani.
- Le cours est évalué par un projet (30%) et par un examen final (70%).

## Notes de cours 2022-2023

#### Cours 1 (15/9/2022) :
  - Un document d'[introduction au fonctionnel et à OCaml](slides/cours-01-yann.pdf) par Yann Régis-Gianas.
  - Un tour d'horizon d'OCaml : [lien sketch](https://sketch.sh/s/H3xyXu6P3YdaHMqOVYXq6b/) ou [markdown](slides/cours-01-tour.md) (copie statique).
  - *Attention* : si vous expérimentez avec [sketch](https://sketch.sh), bien cliquer sur "ML" au lieu de "RE" au début de chaque nouvelle page, pour choisir la syntaxe OCaml et non ReasonML.

#### Cours 2 (22/9/2022) :
  - Les types de données OCaml : [sketch](https://sketch.sh/s/RjxDVUFPNMiZqKxDtzdezN/) et [markdown](slides/cours-02-types.md).
  - Au programme : types de base, types composés (paires, n-uplets, listes), types personnalisés (enregistrements et types algébriques).

#### Cours 3 (29/9/2022) :
  - Compléments sur les listes OCaml : fichier [ml](slides/cours-03-listes.ml)
  - Retour sur les arbres et autres types algébriques OCaml : voir la fin du document du cours 2.
  - Les [outils OCaml](slides/cours-03-outils.md) : toplevel, compilateurs, etc.
  - Les deux programmes complets vus rapidement en fin de cours : [hello.ml](slides/cours-03/simple/hello.ml) et [fib.ml](slides/cours-03/fib/fib.ml).

#### Cours 4 (6/10/2022) :
  - Les fonctions OCaml : le fichier [ocaml](slides/cours-04-fun.ml) de cette année et d'anciennes [notes de cours](slides/cours-04-fun.md) plus détaillées.

#### Cours 5 (13/10/2022) :
  - Encore des fonctions, en particulier étude de quelques fonctions présentes dans le [précédent document](slides/cours-04-fun.md).
  - Quelques [usages avancés des fonctions](slides/cours-05-morefun.ml) juste évoqués rapidement : entiers de Church; suites infinies.
  - La récursivité terminale : fichier [markdown](slides/cours-05-tailrec.md) ou lien [sketch](https://sketch.sh/s/6k9ft6DS3nA6xQjVNa4v1g).

#### Cours 6 (20/10/2022) :
  - Quelques exercices sur la récursivité terminale : voir ce lien [sketch](https://sketch.sh/s/xqq4NfSAyoChnDhjTGemTS)
  - Type option et exceptions : [markdown](slides/cours-06-exn.md) ou [sketch](https://sketch.sh/s/LNYzzbJLVpKgRIEYW5l2pM).

#### Cours 7 (27/10/2022) :
  - Entrées/sorties et graphisme : [markdown7a](slides/cours-07a-io.md), [markdown7b](slides/cours-07b-graphics.md), [pdf](slides/cours-07-io-graphics.pdf) d'origine. Auteur initial de ce cours : R. Treinen.
  - Le [dernier exemple](slides/cours-07) du cours, un peu remanié et prêt à compiler en binaire autonome.

#### Cours 8 (10/11/2022)
  - Structures impératives (références, records mutables, tableaux) :
    [markdown](slides/cours-08-imperatif.md) ou ancien [sketch](https://sketch.sh/s/odCwxaMbe7e5NxgNAboW9e).

#### Cours 9 (17/11/2022)
  - Présentation des ensembles OCaml via Set.Make : fichier [ocaml](slides/cours-09-set.ml)
  - Retour sur l'évaluation d'un programme OCaml (à savoir sa *sémantique*) : ancien [pdf](slides/cours-09-eval.pdf) plus quelques [remarques](slides/cours-09-eval.md) complémentaires.
  - Un petit [évaluateur d'OCaml en OCaml](slides/cours-09).

#### Cours 10 (24/11/2022) + cours 11 (1/12/2022)
  - Typage OCaml et algorithme W d'inférence de type: [markdown](slides/cours-10-typage.md) et quelques [exemples ocaml](slides/cours-10-typage.ml)
  - Sinon, liens vers des articles [slashdot](https://developers.slashdot.org/story/22/11/13/0025250/should-functional-programming-be-the-future-of-software-development) 
et [spectrum](https://spectrum.ieee.org/functional-programming) à propos de la PF.
  - En lien avec le projet : une [étude](http://solitairelaboratory.com/fcfaq.html) du FreeCell de Microsoft Windows. Intéressant, mais le projet utilise un générateur de parties différent.

#### Cours 12 (8/12/2022)
  - Modules et interfaces OCaml : [markdown](slides/cours-12-modules.md).
  - Quelques exercices tirés de l'examen de l'année dernière (cf la section Anciens Examens ci-dessous).


## Travaux pratiques (via Learn-OCaml)

| Groupe   | Enseignant        | Créneau       | Salle         |
|----------|-------------------|---------------|---------------|
| Groupe 1 | Vincent Padovani  | Jeu 14:00     | 2031 (+ 2032) |
| Groupe 2 | Olivier Martinot  | Lun **10:45** | 2031 (+ 2032) |
| Groupe 3 | Pierre Letouzey   | Jeu 10:45     | 2031 (+ 2036) |
| Groupe 4 | Giovanni Bernardi | Ven 10:45     | 2003 (+ 2001) |
| Groupe 5 | Jean-Marie Madiot | Mer 10:45     | 2031 (+ 2032) |
| MathInfo | Giovanni Bernardi | Mer 14:00     | 2031 (+ 2032) |

BioInfo1 avec le Groupe 1, BioInfo2 avec Groupe 2, JapInfo avec Groupe 4.

Début des TP la semaine du 19 septembre 2022.

Les premiers TP utilisent https://pf5.ddns.net , une instance de la plateforme **Learn-OCaml** :
- A la première connexion, cliquer sur "Créer un nouveau token" / "Create a new token".
- Choisissez alors un identifiant ("pseudonyme" ou "nickname") qui commence par votre groupe puis votre nom de famille, par exemple Info3-Skywalker ou MathInfo-Solo.
- Le secret demandé est pf5
- Notez absolument le TOKEN qui vous est attribué. C'est grâce à lui que vous pourrez retrouver votre session lors de votre prochaine connexion.


#### TP7 et TP8 : Morpion

Même si le TP7 commence sur Learn-OCaml comme d'habitude, la suite de ce TP7 puis le TP8 nécessitent d'avoir OCaml sur sa machine.

- Voir [INSTALL.md](INSTALL.md) pour les conseils d'installation d'OCaml sur sa machine. Sur les systèmes recommandés (Debian 11 ou Ubuntu >= 20.04) il s'agit essentiellement d'un `sudo apt install ocaml ocaml-findlib ocaml-dune` (et peut-être aussi `libgraphics-ocaml-dev`).
- Le code fourni pour ces TP est dans le dépôt git [pf5-tp-morpion](https://gaufre.informatique.univ-paris-diderot.fr/pf5-profs/pf5-tp-morpion), que l'on peut récupérer via:
```
git clone https://gaufre.informatique.univ-paris-diderot.fr/pf5-profs/pf5-tp-morpion.git
```

## Projet

**XpatSolver** : recherche automatique de solutions pour plusieurs jeux de solitaire

- Voir le [dépot git](https://gaufre.informatique.univ-paris-diderot.fr/pf5-profs/pf5-projet-2022) dédié à ce projet, qu'il faudra "forker".
  Bien penser à rendre votre "fork" **privé** dès sa création et à ajouter au moins `letouzey` comme Maintainer.
- Dans ce dépôt, voir en particulier le [SUJET](https://gaufre.informatique.univ-paris-diderot.fr/pf5-profs/pf5-projet-2022/blob/master/SUJET.md),
  les [CONSIGNES](https://gaufre.informatique.univ-paris-diderot.fr/pf5-profs/pf5-projet-2022/blob/master/CONSIGNES.md) et l'aide sur
  [git et GitLab](https://gaufre.informatique.univ-paris-diderot.fr/pf5-profs/pf5-projet-2022/blob/master/GIT.md).
- Voir aussi [INSTALL.md](INSTALL.md) ici pour les conseils d'installation d'OCaml et de dune sur sa machine.

Dates des rendus: **15 décembre** pour la partie I et **10 janvier** pour la partie II. Des soutenances de projet seront organisés juste après le second rendu.

Voici la [liste](Rendus.md) (actualisée le 16/12/2022) des numéros de dépôts git qui seront bien pris en compte comme rendus du projet.

## Anciens examens

- [examen 2019/2020](exams/examen1920.pdf) par Y. Regis-Gianas. Correction : [markdown](exams/exam1920.md).

- [examen 2020/2021](exams/examen2021.pdf). [Eléments de correction](exams/exam2021.ml).

- [examen 2021/2022](exams/examen2122.pdf).

- [examen 2022/2023](exams/examen2223.pdf). [Eléments de correction](exams/exam2223.ml).

## Références et bibliographie

OCaml ailleurs sur internet ou dans des livres. Ceci n'est clairement pas exhaustif, et privilégie les ressources accessibles gratuitement.

- Le site principal sur OCaml : https://ocaml.org
- Le manuel d'OCaml : https://ocaml.org/releases/latest/manual.html
- Une bibliographie complète : https://ocaml.org/learn/books.html
- Les [notes de cours](http://www.enseignement.polytechnique.fr/profs/informatique/Jean-Christophe.Filliatre/14-15/INF549/ocaml.pdf) de J.C. Filliâtre à l'X. L'essentiel d'OCaml en 50 pages!
  Et aussi un petit [résumé de la syntaxe](http://www.enseignement.polytechnique.fr/profs/informatique/Jean-Christophe.Filliatre/14-15/INF549/memo-java-ocaml.pdf) comparée avec celle de Java.

#### Quelques Livres

- [Développement d'applications avec OCaml](https://www-apr.lip6.fr/~chaillou/Public/DA-OCAML/index.html), E. Chailloux, P. Manoury, B. Pagano. 2002 mais encore très pertinent!

- [Apprendre à programmer avec OCaml](http://programmer-avec-ocaml.lri.fr/), S. Conchon, J.C. Filliâtre, 2014. Seulement partiellement disponible en ligne, mais beaucoup d'exemples et d'exercices.

- [Real World OCaml](https://dev.realworldocaml.org/), Y. Minsky, A. Madhavapeddy, J. Hickey, 2013. Je le mentionne car ce livre est très connu, mais **attention** même si ce livre parle évidemment d'OCaml il utilise dès le début une bibliothèque alternative (`Base` et `Core`) qui diffère sensiblement de la bibliothèque standard d'OCaml.

- [Unix System Programming in OCaml](http://ocaml.github.io/ocamlunix/), X. Leroy, D. Rémy, 2010.

- [Le langage Caml](http://caml.inria.fr/pub/distrib/books/llc.pdf) P. Weis, X Leroy, 1993-1999.
  Le tout premier livre sur Caml. **Attention** ce livre traite de Caml Light, le précurseur d'OCaml, il y a donc de sensibles différences par endroit (syntaxe, bibliothèques). Mais cela reste une lecture passionnante.
