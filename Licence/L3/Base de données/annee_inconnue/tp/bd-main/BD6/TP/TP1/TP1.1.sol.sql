--a
--echo-all

-- 1. définition de chaque table
\! echo Requête 1:

\d produit

\d usine

\d magasin

\d provenance

-- 2. contenu de chaque table
\! echo Requête 2:

SELECT * FROM produit;
/*RA : produit*/
SELECT * FROM usine;
/*RA : usine*/
SELECT * FROM magasin;
/*RA : magasin*/
SELECT * FROM provenance;
/*RA : provenance*/

-- 2. les villes o\`u il y a une usine;
\! echo Requête 3:

SELECT ville FROM usine;
/*RA : \pi_ville(usine)*/

\! echo Requête 3 sans doublons:


SELECT DISTINCT ville FROM usine;
/*Il existe un opérateur d'élimination des doublons
mais on ne l'évoquera que très briévement dans le cours.
On adoptera la perspective classique dans un cours de base
et on se bornera à l'algèbre relationnelle sur les ensembles
(et non sur les multi ensembles)*/

\! echo      Requête 4:

SELECT nom_prod, couleur FROM produit;
/*RA : \pi_{nom_prod,couleur}(produit)*/
\! echo      Requête 5:

SELECT ref_prod, quantite FROM provenance WHERE ref_mag=14;
/*RA : \pi_{ref_prod,quantité}\sigma_{ref_mag=14}(provenance)
Commenter la requête moins efficace :
\sigma_{ref_mag=14}\pi_{ref_prod,quantité}(provenance)
(Règle d'optimisation générale : toujours pousser les sélections quand c'est possible.)*/

\! echo      Requête 6:

SELECT * FROM usine WHERE ville = 'Marseille';
/*RA : \sigma_{ville = 'Marseille}(usine)*/

\! echo      Requête 7:

SELECT ref_mag FROM provenance WHERE ref_usine = 109 AND ref_prod = 1;
/*RA : \pi_{ref_pmag}\sigma_{ref_usine = 109 \wedge ref_prod = 1}(provenance)*/

\! echo      Requête 8:

SELECT ref_prod, nom_prod FROM produit WHERE couleur = 'rouge';
/*RA : \pi_{ref_prod, nom_prod}\sigma_{couleur = 'rouge'}(produit)*/

\! echo      Requête 9:

SELECT nom_mag FROM magasin WHERE ville LIKE 'L%';
/*Pas d'opérateur sur les types comme LIKE dans le modèle de l'algèbre
relationnelle vu en cours. On peut éventuellement le mettre tel quel dans
les conditions de sélection (on utilise bien les opérateurs arithmétiques).
Dans ce cas RA : \pi_{nom_mag}\sigma_{ville LIKE 'L%'}(magasin)*/

\! echo      Requête 10:

SELECT ref_prod, nom_prod FROM produit WHERE nom_prod LIKE 'casse%';
/*Idem, RA : \pi_{ref_prod, nom_prod}\sigma_{nom_prod LIKE 'casse%'}(produit)*/

\! echo      Requête 11:

SELECT ref_mag FROM provenance;
/*RA : \pi_{ref_mag}(provenance)*/

\! echo      Requête 11 sans doublons:

SELECT DISTINCT ref_mag FROM provenance;
/*Dire qu'on mentionnera plus tard dans le cours un opérateur d'élimination des doublons,
mais qu'on ne l'utilisera pas.*/

\! echo      Requête 12:

SELECT nom_prod, couleur FROM produit WHERE poids BETWEEN 15 AND 45;
/*RA : \pi_{nom_prod, couleur}\sigma(poids >= 15 \wedge poids <= 45)(produit)*/

\! echo      Requête 12 2ème version:

SELECT nom_prod, couleur FROM produit WHERE poids >= 15 AND poids <= 45;
/*Idem*/

\! echo      Requête 13:

SELECT nom_prod FROM produit WHERE (couleur = 'jaune' OR couleur = 'bleu') 
                                   AND poids <= 20;
/*RA : \pi_{nom_prod}\sigma{(couleur = 'jaune' \vee couleur = 'bleu')\wedge poids <= 20}(produit)
ou bien
\pi_{nom_prod}(\sigma{couleur = 'jaune' \vee couleur = 'bleu'}(produit)\cap \sigma{poids <= 20}(produit))
*/
\! echo      Requête 14:

SELECT nom_prod FROM produit WHERE couleur = 'jaune' OR couleur = 'bleu' 
                                   AND poids <= 20; 

/*AND est prioritaire sur OR (https://www.postgresql.org/docs/7.2/sql-precedence.html)
RA: \pi_{nom_prod}\sigma{(couleur = 'jaune' \vee (couleur = 'bleu'\wedge poids <= 20)}(produit)
ou bien
\pi_{nom_prod}(\sigma{couleur = 'jaune'}(produit)\cup \sigma{couleur = 'bleu' \wedge poids <= 20}(produit))*/                                   

\! echo      Requête 15:

SELECT nom_prod FROM produit WHERE nom_prod LIKE 'lampe%' OR poids >= 30;
/*RA: pi_{nom_prod}\sigma{nom_prod LIKE 'lampe%' \vee poids >=30}(produit))
ou
pi_{nom_prod}(\sigma_{nom_prod LIKE 'lampe%'}(produit)\cup \sigma{nom_prod LIKE 'lampe%' \vee poids >=30}(produit))*/

\! echo      Requête 16:

SELECT ref_mag FROM magasin WHERE nom_mag = 'NULL';
/* \pi_{ref_mag} (\sigma_{nom_mag='NULL'}(magasin)) 

Attention ici SELECT * FROM magasin where nom_mag IS NULL ne renvoie qu'un seul résultat. Commenter
la différence entre la valeur NULL et la chaîne de caractères nulle, entre la chaîne vide et la valeur
NULL. Observer dans le fichier de données : (32,NULL,'Rennes'),(34,'NULL','Metz'),(36,'','Nantes');
On peut également tester : SELECT concat(nom_mag,'bla') FROM magasin where ville='Rennes';
versus select concat(nom_mag,'bla') from magasin where ville='Nantes'; et constater que dans le
contexte de la concaténation, NULL est traité comme la chaîne vide (contraster par exemple avec java,
où NULL+"bla" donne "NULLbla").*/


\! echo      Requête 17:

SELECT ref_mag FROM magasin WHERE nom_mag is NULL;
/* Là encore, la variante de l'algèbre relationnelle qui sera vue en cours ne prendra pas en compte
les valeurs nulles.*/

\! echo      Requête 18:

SELECT ref_usine FROM usine WHERE nom_usine = 'martin' AND ville = 'Nantes';
/*\pi_{ref_usine}\sigma_{nom_usine = 'martin' \wedge ville = 'Nantes'}(usine)*/
SELECT ref_prod FROM provenance WHERE ref_usine = 109;
/*\pi_{ref_prod}\sigma_{ref_usine=109}(provenance)*/
SELECT ref_prod FROM usine,provenance WHERE usine.ref_usine = provenance.ref_usine 
                                            AND nom_usine =  'martin' AND ville = 'Nantes';
/*\pi_{ref_prod}\sigma_{nom_usine =  'martin' \wedge ville = 'Nantes' \wedge usine.ref_usine = provenance.ref_usine}(usine \times provenance)
ou
\pi_{ref_prod}\sigma_{nom_usine =  'martin' \wedge ville = 'Nantes'}(usine \bowtie provenance)
où bowtie est la jointure naturelle, on peut aussi utiliser une theta jointure
Remarque : dans les plans d'éxecution on essaie évidement d'éviter les produits cartésiens (\times)
et on réalise directement les jointures (\bowtie) de la manière la plus optimisée possible (il y a différents
types de join qui sont implémentés en pratique (essayez de préfixer vos requêtes avec EXPLAIN
pour voir les plans d'éxecution).*/

\! echo      Requête 19:

SELECT nom_usine FROM usine,magasin WHERE usine.ville = magasin.ville;
/*\pi_{nom_usine}(usine \bowtie magasin)*/

\! echo      Requête 20:

SELECT ref_prod,quantite FROM magasin,provenance WHERE magasin.ref_mag = provenance.ref_mag
                               AND magasin.nom_mag LIKE 'P%';
/*\pi_{ref_prod,quantite}(magasin \bowtie provenance)*/

\! echo      Requête 21:

SELECT nom_usine FROM produit as p ,usine as u,provenance  as pr WHERE 
                      p.nom_prod = 'ordinateur' AND  u.ref_usine = pr.ref_usine 
                      AND p.ref_prod = pr.ref_prod;
/*\pi_{nom_usine}\sigma_{nom_prod = 'ordinateur'}(produit \bowtie (usine \bowtie provenance)*/
\! echo      Requête 22:

SELECT p1.nom_prod FROM produit as p1, produit as p2 WHERE p2.ref_prod = p1.poids;
/*\pi_{p2.nom_prod}\sigma_{p1.ref_prod = p2.poids}(p1.produit \times p2.produit) (abbréviation souvent rencontrée
mais la forme correcte serait plutôt :
\pi_{nom_prod}\sigma_{ref_prod_2 = poids}(produit \times \rho_{ref_prod_2<--ref_prod, ..., poids_2<--poids}produit)
souvent notée aussi \pi_{nom_prod}\sigma_{ref_prod_2 = poids}(produit \times \rho_{ref_prod_2/ref_prod, ..., poids_2/poids}produit)
*/

/*On peut aussi donner les variantes avec l'opérateur de renommage, mais c'est peut être
un peu prématuré à ce stade (à partir du slide 88 dans le cours).*/


