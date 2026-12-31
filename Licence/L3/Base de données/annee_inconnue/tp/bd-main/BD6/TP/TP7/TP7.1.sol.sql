\echo Question 1
-- 1. Quelles sont les coureurs sans pays ?

SELECT * FROM coureurs WHERE codePays IS NULL;
-- 1 reponse

\echo Question 2
-- 2. Affichez avec une réquête le nombre de coureurs et le nombre de coureurs qui ont un pays.

SELECT COUNT(numerocoureur) as coureurs , COUNT(codePays) as "courreurs avec pays"
FROM coureurs;
-- 1 reponse: 11 et 10

\echo Question 3
-- 3. Quels sont, pour chaque étape, les coureurs (numéros et nom) ayant participé à l’étape.

SELECT numerocoureur, nomcoureur, numeroetape
FROM temps natural join coureurs 
ORDER BY numeroetape;
-- 28 reponses

\echo Question 4
-- 4. Le nombre total de coureurs

SELECT COUNT(*)
FROM coureurs;
-- 1 reponse: 11

\echo Question 5
-- 5. Le temps moyen et le nombre total de kilomètres parcourus par le coureur numéro 31 sur l’ensemble du tour.

SELECT AVG(tempsRealise) as "temps moyen" , SUM(nbKm) as "nombre kilomètres"
FROM etapes natural join temps
WHERE  numeroCoureur=31;
-- 1 reponse: 40857.5 |       730

\echo Question 6
-- 6. L’étape comportant le plus grand nombre de kilomètres.

SELECT *
FROM etapes
WHERE nbKm IN  (SELECT MAX(nbKm) FROM etapes);

-- autre solution

SELECT *
FROM etapes
WHERE nbKm = (SELECT MAX(nbKm) FROM etapes);


\echo Question 7
-- 7. Le nom des coureurs ayant réalisé le meilleur temps pour l’étape numéro 2.

SELECT nomCoureur
FROM temps natural join coureurs 
WHERE numeroEtape=2 
AND tempsRealise IN
     (SELECT MIN(tempsRealise)
     FROM temps
     WHERE numeroEtape=2);

--ou
SELECT nomCoureur
FROM temps natural join coureurs
WHERE numeroEtape=2 
AND tempsRealise =
     (SELECT MIN(tempsRealise)
     FROM temps
     WHERE numeroEtape=2);
-- 6 reponses


\echo Question 8
-- 8. La vitesse moyenne de chaque coureur pour la dernière étape.

SELECT nomcoureur,
       CAST(nbKm/(EXTRACT(hour FROM tempsrealise) +
             EXTRACT(minute FROM tempsrealise)/60 +
             EXTRACT(seconds FROM tempsrealise)/3600) AS DECIMAL(7,4))
       AS "vitesse moyenne"
FROM temps natural join etapes natural join coureurs
WHERE numeroetape = (select max(numeroetape) from etapes) 
ORDER BY "vitesse moyenne" ;
-- 5 reponses 


--même chose avec vues
DROP VIEW my_view CASCADE;
CREATE VIEW my_view AS SELECT nomcoureur,
       CAST(nbKm/(EXTRACT(hour FROM tempsrealise) +
             EXTRACT(minute FROM tempsrealise)/60 +
             EXTRACT(seconds FROM tempsrealise)/3600) AS DECIMAL(7,4))
       AS vitesse_moyenne,numeroetape
FROM temps natural join etapes natural join coureurs;

SELECT nomcoureur, vitesse_moyenne FROM my_view
WHERE numeroetape = (select max(numeroetape) from etapes) 
ORDER BY vitesse_moyenne ;


\echo Question 9
-- 9. L'âge moyen de coureurs
select avg( extract(year from current_date) - extract(year from datenaiss) )::DECIMAL(5,2) as "age moyen"
from coureurs;


\echo Question 10
-- 10. Le nombre de coureurs dont l'âge > l'âge moyen.
select count(*)
from coureurs
where (extract(year from current_date) - extract(year from datenaiss)) >
       (select avg( extract(year from current_date) - extract(year from datenaiss) )
       from coureurs);
       
       
       --- ou ---
       
       WITH Ages(numeroCoureur, age) AS
(SELECT numerocoureur, (extract(year from current_date) - extract(year from datenaiss))::INTEGER as age from coureurs )
SELECT COUNT(numeroCoureur) from Ages
WHERE age> (select AVG(age) from Ages) ;
      




\echo Question 11
-- 11. Le nombre de coureurs par équipe.
SELECT COUNT(numerocoureur), codeequipe
FROM coureurs
GROUP BY codeequipe;
-- 7 reponses

\echo Question 12
-- 12. Le nombre de coureurs par équipe avec le nom et le code de l'équipe
SELECT COUNT(numerocoureur), codeequipe, nomequipe
FROM coureurs natural join equipestour
GROUP BY codeequipe, nomequipe;
 
\echo Question 13
\echo Le meilleur temps réalisé par équipe pour l’étape numéro 2.

SELECT codeequipe, MIN(tempsrealise)
FROM temps  natural join coureurs 
WHERE  numeroetape=2
GROUP BY codeequipe;
-- 7 reponses

\echo Question 14
\echo Le meilleur temps réalisé par équipe pour l’étape la plus courte.
SELECT distinct codeequipe, MIN(tempsrealise)
FROM temps  natural join coureurs 
WHERE  numeroetape = (SELECT numeroetape
                      from etapes
                      where nbkm = (select min(nbkm)
		                    from etapes)
		      )	    
GROUP BY codeequipe;
-- 4 reponses


\echo Question 15
\echo Le meilleur temps réalisé par équipe par étape.

SELECT numeroetape, codeequipe, MIN(tempsrealise)
FROM temps natural join coureurs  
--WHERE t.numerocoureur=c.numerocoureur
GROUP BY numeroetape, codeequipe
ORDER BY numeroetape;
-- 24 reponses

\echo Question 16
--  Pour chaque étape l'écart de temps entre le pire et le meilleur coureur.
select numeroetape, max(tempsrealise) - min(tempsrealise)
FROM temps
group by numeroetape
order by numeroetape;

\echo Question 17
\echo  Les équipes ayant au moins 2 coureurs et leur nombre de coureurs.

SELECT COUNT(numerocoureur), codeequipe
FROM coureurs 
GROUP BY codeequipe
HAVING COUNT(*) >= 2;
-- 3 reponses

\echo Question 18
\echo Donner la liste des coureurs (numéros) ayant participé à toutes les étapes.

SELECT numerocoureur
FROM temps
GROUP BY numerocoureur 
HAVING COUNT(numeroetape)=(SELECT COUNT(*) FROM etapes);
-- 5 reponses




\echo Question 19
--  La vitesse moyenne sur l’ensemble du tour par coureur, pour chaque coureur ayant participé à au moins 3 étapes.

SELECT numerocoureur, nomcoureur,
       sum(nbkm)/sum(  (EXTRACT(hour FROM tempsrealise)
       + EXTRACT(minute FROM tempsrealise)/60
       + EXTRACT(seconds FROM tempsrealise)/3600) ) as "vitesse moyenne"
FROM temps natural join etapes natural join coureurs
WHERE numerocoureur IN  
    (SELECT numerocoureur
    FROM temps
    GROUP BY numerocoureur
    HAVING COUNT(numeroetape)>=3)
GROUP BY numerocoureur, nomcoureur;
-- 7 reponses

\echo Question 20
--  Donner le temps total réalisé pour chaque coureur n'ayant pas abandonné.
DROP VIEW IF EXISTS tempstotal CASCADE;

CREATE VIEW tempstotal AS
SELECT numerocoureur, SUM(tempsrealise) as t 
FROM temps 
GROUP BY numerocoureur 
HAVING count(*)= (select count(*) from etapes);

-- 5 reponses 

\echo Question 21
--  Donner le numéro du maillot jaune à la fin du Tour.

--DROP VIEW IF EXISTS meilleurtemps CASCADE;
--CREATE VIEW meilleurtemps AS
--SELECT min(t) AS best FROM tempstotal;

SELECT numerocoureur
FROM tempstotal
where  t = (select min(t)
            from tempstotal
	   );

-- 1 reponse: 31

\echo Question 22.
--  Refaire la requête précédente sans utilisantion de la vue.

WITH total(numerocoureur, t)
as ( SELECT numerocoureur, SUM(tempsrealise)  
     FROM temps 
     GROUP BY numerocoureur 
     HAVING count(*)= (select count(*) from etapes)
     )
SELECT numerocoureur
FROM total
where  t = (select min(t)
            from total
	   );

\echo Question 23
-- 23. Donner le temps total réalisé après chaque étape pour chaque joueur.

--DROP VIEW IF EXISTS tempstotalet CASCADE;
--CREATE VIEW tempstotalet AS
SELECT numerocoureur ,
       t1.numeroetape as numet,
       SUM(t2.tempsrealise) as t
FROM temps t1  join temps t2 using( numerocoureur ) 
WHERE t1.numeroetape >= t2.numeroetape 
GROUP BY numerocoureur, t1.numeroetape;
-- 28 reponses

\echo Question 24
-- Donner le numéro du maillot jaune à la fin de chaque étape.

-- la table with de la question precedente
with cumultime( numerocoureur, numeroetape, tmpcumul ) AS
 (SELECT numerocoureur ,
       t1.numeroetape ,
       SUM(t2.tempsrealise) 
       FROM temps t1  join temps t2 using( numerocoureur ) 
       WHERE t1.numeroetape >= t2.numeroetape 
       GROUP BY numerocoureur, t1.numeroetape )
       
select   numerocoureur, nomcoureur, numeroEtape , cumultime.tmpcumul       
from (select numeroetape, min(tmpcumul) as mintime
      from cumultime
      group by numeroetape) as besttime
      natural join cumultime 
      natural join coureurs
where besttime.mintime = cumultime.tmpcumul 
order by numeroetape; 

\echo Question 25
\echo   Donnez la liste des coureurs (noms et numéros) ayant gagné au moins une étape.
select distinct numerocoureur, nomcoureur
from  (select numeroetape, min(tempsrealise) as tempsrealise
       from temps
       group by numeroetape) bestetape
       natural join temps natural join coureurs;

-- 6 reponses

\echo Question 26
-- 26. Pour chaque équipe dont au moins un des coureurs a terminé le Tour de France, donner le numéro du coureur le mieux classé.


with tmp( numerocoureur, tempstotal) as ( --numerocoureur et temps total pour les coureur qui ont terminé la tour de france
     select numerocoureur, sum(tempsrealise)
     from temps
     group by numerocoureur
     having count(*) = (select count(*) from etapes)
),
besttimeequipe( codeequipe, tempstotal ) as --min temps total par equipe
(
     select codeequipe, min( tempstotal )
     from tmp natural join coureurs 
     group by codeequipe
)
select numerocoureur, nomCoureur, codeEquipe
from tmp natural join coureurs natural join besttimeequipe;


--DROP VIEW IF EXISTS tempsplusequipe;
--CREATE VIEW tempsplusequipe AS
--SELECT c.numerocoureur, c.codeequipe, t 
--FROM tempstotal, coureurs c
--WHERE tempstotal.numerocoureur = c.numerocoureur;

--SELECT numerocoureur FROM tempsplusequipe 
--WHERE (t,codeequipe) IN (SELECT min(t), codeequipe FROM tempsplusequipe GROUP BY codeequipe);
-- 4 reponses

--\echo Question 27
-- 27. Quelle est la vitesse moyenne en contre-la-montre pour chaque coureur ?

--SELECT numerocoureur,AVG(nbKm/(EXTRACT(hour FROM tempsrealise) + EXTRACT(minute FROM tempsrealise)/60 + EXTRACT(seconds FROM tempsrealise)/3600))
--AS vitessemoyenne 
--FROM temps NATURAL JOIN etapes e 
--WHERE nbkm < 60
--GROUP BY numerocoureur;
-- 5 reponses

\echo Question 27
--  Quelles équipes ont au moins 2 coureurs ayant participé à la dernière étape ?

SELECT codeequipe 
FROM temps NATURAL JOIN coureurs 
WHERE numeroetape = (select max(numeroetape) from etapes)
GROUP BY codeequipe
HAVING count(*)>=2;
-- FDJ 

\echo Question 28
--  Quels sont les Français ayant terminé le Tour de France ?
select numerocoureur, nomCoureur
from  coureurs natural join pays
where nomPays='France' and numeroCoureur IN (select numerocoureur
                                             from temps
					     group by numerocoureur
					     having count(*) = (select count(*)
					                        from etapes)
								);
