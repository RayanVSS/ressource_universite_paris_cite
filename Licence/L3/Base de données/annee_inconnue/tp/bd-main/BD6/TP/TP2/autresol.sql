
\! echo 4.1

SELECT nom FROM equipes WHERE pays NOT IN (SELECT pays FROM tournois);

\! echo 4.2 

SELECT nom FROM equipes WHERE eid NOT IN 
(SELECT gagnant FROM matchs WHERE tour = 'finale' UNION
SELECT perdant FROM matchs WHERE tour = 'finale');

\! echo 4.3


SELECT annee FROM tournois WHERE tid NOT IN (SELECT tournois FROM matchs WHERE gagnant IN (SELECT eid FROM equipes WHERE nom = 'XV de France'));

SELECT annee FROM tournois WHERE tid NOT IN (SELECT tournois FROM matchs, equipes WHERE nom = 'XV de France' AND eid = gagnant);

\! echo 4.4

SELECT nom FROM equipes WHERE eid NOT IN (SELECT perdant FROM matchs);
