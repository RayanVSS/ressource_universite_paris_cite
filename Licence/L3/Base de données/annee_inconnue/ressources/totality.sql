CREATE SCHEMA IF NOT EXISTS bebes;
SET search_path TO bebes;
DROP VIEW bebes_VA;
DROP TABLE bebes;
CREATE TABLE bebes(state char(2), sex char(1), year int, name varchar, count int);

--Télécharger le fichier suivant dans le répértoire courant :
--https://www.kaggle.com/datasets/donkea/ssa-names-1910-2021?resource=download

\COPY bebes(state, sex, year, name, count) from './ssa-names-2022-MAY-complete.csv' delimiter ',' CSV HEADER;

--Executer la requête suivante :
SELECT count(*) from bebes;

--Nous avons affaire à de grosses données (6 311 504 tuples), on décide donc de créer une vue plus petite
--(154 400 tuples) où on se restreint à l'état de Virginie :
CREATE OR REPLACE VIEW bebes_VA AS (
	select * from bebes where state='VA'
	);


--On veut maintenant retourner les prénoms donnés durant chaque décennie 
--pour laquelle la base de données comporte des informations, sans doublon, par ordre alphabétique.
--L'évaluation de cette première requête termine (EXPLAIN nous sert à afficher le plan d'execution
--sans éxecuter la requête, mais vous pouvez exécuter la requête seule en enlevant EXPLAIN ou en
--ajoutant analyse après EXPLAIN si vous voulez voir  le plan en plus) :
EXPLAIN SELECT DISTINCT name
FROM bebes_VA
group by name
HAVING COUNT(distinct year/10)=(SELECT count(distinct year/10) from bebes_VA)
ORDER BY name;

-- La requête s'éxecute (si vous enlevez EXPLAIN ou ajoutez ANALYSE après EXPLAIN, bien sûr...).
-- Voilà le plan que vous obtenez :
--                                            QUERY PLAN                                            
--------------------------------------------------------------------------------------------------
-- Unique  (cost=169737.96..187696.75 rows=37 width=6)
--   InitPlan 1 (returns $1)
--     ->  Aggregate  (cost=90052.02..90052.03 rows=1 width=8)
--           ->  Gather  (cost=1000.00..89331.45 rows=144115 width=4)
--                 Workers Planned: 2
--                 ->  Parallel Seq Scan on bebes bebes_1  (cost=0.00..73919.95 rows=60048 width=4)
--                       Filter: (state = 'VA'::bpchar)
--   ->  GroupAggregate  (cost=79685.93..97644.62 rows=37 width=6)
--         Group Key: bebes.name
--         Filter: (count(DISTINCT (bebes.year / 10)) = $1)
--         ->  Gather Merge  (cost=79685.93..96470.50 rows=144115 width=10)
--               Workers Planned: 2
--               ->  Sort  (cost=78685.91..78836.03 rows=60048 width=10)
--                     Sort Key: bebes.name
--                     ->  Parallel Seq Scan on bebes  (cost=0.00..73919.95 rows=60048 width=10)
--                           Filter: (state = 'VA'::bpchar)
--(16 rows)


-- Bonne chance avec celle-ci :
EXPLAIN  SELECT DISTINCT name
FROM bebes_VA b
WHERE NOT EXISTS (
	SELECT * FROM bebes_VA b2 where b2.year/10 NOT IN (
		SELECT b3.year/10 FROM bebes_VA b3 where b.name=b3.name
		)
	)
ORDER BY b.name ;

--Voilà le plan que vous obtenez (nested loop dans le plan d'éxecution signifie que l'on fait
--une boucle imbriquée, ici 154 400 * 154 400 = 23 839 360 000 itérations de boucle, infaisable en pratique...):

--                                             QUERY PLAN                                            
--------------------------------------------------------------------------------------------------
-- Unique  (cost=80685.93..704707955530784.88 rows=7461 width=6)
--   ->  Nested Loop Anti Join  (cost=80685.93..704707955530604.75 rows=72058 width=6)
--         Join Filter: (NOT (SubPlan 1))
--         ->  Gather Merge  (cost=79685.93..96470.50 rows=144115 width=6)
--               Workers Planned: 2
--               ->  Sort  (cost=78685.91..78836.03 rows=60048 width=6)
--                     Sort Key: bebes.name
--                     ->  Parallel Seq Scan on bebes  (cost=0.00..73919.95 rows=60048 width=6)
--                           Filter: (state = 'VA'::bpchar)
--         ->  Materialize  (cost=1000.00..90615.02 rows=144115 width=4)
--               ->  Gather  (cost=1000.00..89331.45 rows=144115 width=4)
--                     Workers Planned: 2
--                     ->  Parallel Seq Scan on bebes bebes_1  (cost=0.00..73919.95 rows=60048 width=4)
--                           Filter: (state = 'VA'::bpchar)
--         SubPlan 1
--          ->  Seq Scan on bebes bebes_2  (cost=0.00..135721.14 rows=19 width=4)
--                 Filter: ((state = 'VA'::bpchar) AND ((bebes.name)::text = (name)::text))
--(17 rows)

--Morale : pour les conditions de totalité, privilégiez l'agrégation ! Les sous requêtes imbriquées sont typiquement mal optimisées par les SGBDs.

--Remarque : si vous voulez compter le nombre de noms de bébés retournés par la requête, utilisez une sous requête :

SELECT COUNT(DISTINCT name) from bebes_va where name IN (
	SELECT name
	FROM bebes_VA
	GROUP BY name
	HAVING COUNT(distinct year/10)=(
		SELECT COUNT(distinct year/10) from bebes_VA
		)
	ORDER BY name
	);


--Notez que la table bebes n'a pas de contrainte de clef primaire, ce qui est mal.
--Exercice : déterminez et créez une clef primaire pour cette table.


--Si plus rien ne marche après avoir exécuté une ancienne version diabolique - i.e., sans DROP table bebes ; - de ce script plusieurs fois,
--tuez toutes les requêtes en cours d'éxecution (solution radicale à ne pas employer en production) :

--SELECT pg_cancel_backend(pid)
--FROM pg_stat_activity
--WHERE state = 'active' and pid <> pg_backend_pid(); 
--cf. par exemple https://www.sqlprostudio.com/blog/8-killing-cancelling-a-long-running-postgres-query