--Pour expliquer le résultat de \d on peut consulter https://dgriessinger.developpez.com/postgresql/sequences/
-- on parlera des serial dans la partie DDL du cours

\! echo Requête 1.1:
SELECT * FROM tournois;
SELECT * FROM matchs;
SELECT * FROM equipes;
SELECT * FROM participation;

\! echo Requête 1.2:
SELECT annee FROM tournois WHERE pays = 'Nouvelle-Zélande';

\! echo Requête 1.3:
SELECT pays FROM equipes WHERE nom = 'XV de France';

\! echo Requête 1.4:
SELECT DISTINCT gagnant FROM matchs ;


\! echo Requête 2.1:
SELECT DISTINCT e.nom FROM equipes AS e, matchs AS m WHERE m.gagnant = e.eid;

\! echo Requête 2.2:
SELECT DISTINCT t.nom, t.annee 
FROM tournois as t, matchs as m 
WHERE t.tid = m.tournois AND m.perdant = 2;

\! echo Requête 2.3:
SELECT DISTINCT m.mid
FROM matchs AS m, equipes AS e
WHERE e.eid = m.perdant AND e.nom = 'Wallabies';

\! echo Requête 2.4:
SELECT DISTINCT m.mid
FROM matchs AS m, equipes AS e
WHERE (m.gagnant = e.eid OR m.perdant = e.eid) AND e.nom = 'All Blacks';

\! echo Requête 2.5:
SELECT DISTINCT p.eid
FROM tournois AS t, participation AS p
WHERE p.tid = t.tid AND t.annee = 1991;


\! echo Requête 3.1:
SELECT DISTINCT e.nom
FROM tournois AS t, participation AS p, equipes AS e
WHERE e.eid = p.eid AND p.tid = t.tid AND t.annee = 1991;

\! echo Requête 3.2:
SELECT t.nom, t.annee
FROM tournois AS t, matchs AS m, equipes AS e
WHERE t.tid = m.tournois AND m.perdant = e.eid AND e.nom = 'XV de France';

\! echo Requête 3.3:
SELECT e.nom, t.annee
FROM tournois AS t, matchs AS m, equipes AS e
WHERE t.tid = m.tournois AND m.gagnant = e.eid AND m.tour = 'finale';

\! echo Requête 3.4:
SELECT DISTINCT e.nom
FROM equipes AS e, matchs AS m1, matchs AS m2
WHERE e.eid = m1.gagnant AND e.eid = m2.perdant AND m1.tournois = m2.tournois;

\! echo Requête 3.5:
SELECT nom                      --deux fois gagnant
FROM matchs m1, matchs m2, equipes e 
WHERE m1.gagnant = m2.gagnant and m1.gagnant = e.eid and m1.mid <> m2.mid 
AND m1.tour='finale' and m2.tour = 'finale'
UNION
SELECT nom                    --deux fois perdant
FROM matchs m1, matchs m2, equipes e 
WHERE m1.perdant = m2.perdant and m1.perdant = e.eid 
AND m1.mid <> m2.mid and m1.tour='finale' and m2.tour = 'finale'
UNION
SELECT nom                    --une fois gagnant et une fois perdant
FROM matchs m1, matchs m2, equipes e 
WHERE m1.gagnant = m2.perdant and m1.gagnant = e.eid 
AND m1.tour='finale' and m2.tour = 'finale' ;

--autre solution (même resultat)
/*
select distinct nom
from matchs m1, matchs m2, equipes e   
where  ( m1.gagnant = m2.gagnant and m1.gagnant = e.eid 
	    or 
		m1.perdant = m2.perdant and m1.perdant = e.eid 
		or 
		m1.gagnant = m2.perdant and m1.gagnant = e.eid 
		) 	
	  and m1.mid <> m2.mid and m1.tour='finale' and m2.tour = 'finale';
*/

-- autre solu (avec agregats) (même resultat)
/*
SELECT e.nom
FROM (equipes JOIN matchs on eid=perdant or eid=gagnant) AS e
WHERE e.tour='finale'
GROUP BY e.eid
HAVING COUNT(e.mid)>=2 ;
*/

 \! echo Requête 4.1:
 SELECT e.nom, e.pays
 FROM equipes AS e
 WHERE NOT EXISTS(SELECT *
                  FROM tournois AS t
		  WHERE t.pays = e.pays AND t.nom = 'Coupe du Monde');
  
\! echo Requête 4.2:
 SELECT e.nom
 FROM equipes AS e
 WHERE NOT EXISTS(SELECT *
                  FROM matchs AS m
		  WHERE m.tour = 'finale' AND (m.gagnant = e.eid OR m.perdant = e.eid));
 
\! echo Requête 4.3:
--\! echo cette \"solution\" \(?\) affiche aussi les tournois où XV de France n''a pas participé
/* 
SELECT t.nom, t.annee
FROM tournois AS t, equipes AS e
WHERE e.nom  = 'XV de France' AND NOT EXISTS(SELECT *
                                             FROM matchs AS m
				      WHERE m.tournois = t.tid AND m.gagnant = e.eid);
*/

 \! echo Affiche les tournois où XV de France a participé et perdu tous ses matchs.
 SELECT t.nom, t.annee
 FROM tournois AS t, matchs AS m, equipes AS e
 WHERE m.tournois=t.tid and m.perdant=e.eid and e.nom= 'XV de France' AND 
 NOT EXISTS(SELECT *
            from matchs as m2
	    where m2.tournois=t.tid AND m2.gagnant=e.eid);

-- Le XV de France a participé et aucune victoire n'est enregistrée. 
-- Donne une solution plus large (ne sélectionne pas explicitement les tournois où le XV de France a enregistré une défaite).
/* 
SELECT t.nom, t.annee
FROM tournois AS t, equipes AS e, participation as p
WHERE p.tid = t.tid AND p.eid = e.eid AND e.nom  = 'XV de France' AND 
            NOT EXISTS(SELECT * FROM matchs AS m
				      WHERE m.tournois = t.tid AND m.gagnant = e.eid);
*/


 \! echo Requête 4.4:
 --\! echo Cette \"solution\" \(?\) affiche aussi les équipes sans participation.
/* 
 SELECT e.nom
 FROM equipes AS e
 WHERE NOT EXISTS(SELECT *
                  FROM matchs AS m
		  WHERE m.perdant = e.eid);
*/
 
 \! echo Cette solution donne les équipes qui ont participé et qui n''ont jamais perdu. 
 \! echo Cependant, les données semblent être au moins incomplètes. 
 \! echo Les équipes « Les braves cerisiers » et « Azzuri » ont participé et n''ont jamais perdu, mais n''ont jamais joué de finale.

 SELECT DISTINCT e.nom
 FROM equipes AS e, participation AS p 
 WHERE p.eid = e.eid AND NOT EXISTS(SELECT *
                  FROM matchs AS m
                  WHERE m.perdant = e.eid);


\! echo Requête 4.5:
-- Noms des équipes qui n'ont participé à aucune tournoi
SELECT nom
FROM equipes
WHERE eid NOT IN (SELECT eid
                  FROM participation);


-- Autres questions similaires
-- Noms des équipes qui ont participé à un tournoi, mais qui n'ont aucun match enregistré dans les données.
/* 
 SELECT DISTINCT e.nom
 FROM equipes AS e, participation AS p 
 WHERE p.eid = e.eid AND e.eid NOT IN
 (SELECT distinct m.perdant as x from matchs m
  UNION
  SELECT distinct m.gagnant as x from matchs m); 
*/

-- Noms des équipes pour lesquelles aucun match n'est présent dans les données.
/* 
  SELECT distinct e.nom FROM equipes e WHERE e.eid NOT IN
 (SELECT distinct m.perdant as x from matchs m
  UNION
  SELECT distinct m.gagnant as x from matchs m); 
*/

\! echo Requête 4.6:
-- \! echo Tournois sans matchs enregistrés
SELECT nom FROM tournois
WHERE tid NOT IN (SELECT tournois FROM matchs);

 --- ou ---
-- \! echo Requête 4.6 autre solution (même resultat):
-- \! echo Tournois pour lesquels aucune participation n''a été enregistrée.
/* 
SELECT nom
FROM tournois
WHERE tid NOT IN (SELECT tid FROM participation);
*/





