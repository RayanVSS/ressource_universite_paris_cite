CREATE SCHEMA blockchain;

SET search_path TO blockchain;

\i blockchain.sql
\d

#              Liste des relations
#   Schéma   |    Nom    | Type  | Propriétaire 
#------------+-----------+-------+--------------
# blockchain | adresse   | table | amelie
# blockchain | bloc      | table | amelie
# blockchain | entree    | table | amelie
# blockchain | personne  | table | amelie
# blockchain | sortie    | table | amelie
# blockchain | transfert | table | amelie
#(6 lignes)

# Les trois requêtes suivantes (de la moins efficace à la plus efficace) calculent toutes le nombre de transferts auxquels a prit part l’adresse ’1FpqQn’.
# Notez le temps d'éxecution extrêmement lent (rapporté à la petite taille des données des tables entree et sortie) de la première. La disjonction utilisée
# dans la condition de jointure empêche visiblement l'optimiseur de choisir un algorithme de jointure performant.

EXPLAIN ANALYZE SELECT COUNT(distinct t.txid) FROM transfert t, entree e, sortie s
WHERE (e.adresseid = '1FpqQn' AND t.txid = e.txid) OR (s.adresseid = '1FpqQn' AND t.txid = s.txid);

#                                                                       QUERY PLAN                                                                        
#---------------------------------------------------------------------------------------------------------------------------------------------------------
# Aggregate  (cost=1602551.21..1602551.22 rows=1 width=8) (actual time=18980.916..18980.920 rows=1 loops=1)
#   ->  Nested Loop  (cost=0.00..1602521.44 rows=11908 width=4) (actual time=1.331..18973.330 rows=11907 loops=1)
#         Join Filter: ((((e.adresseid)::text = '1FpqQn'::text) AND (t.txid = e.txid)) OR (((s.adresseid)::text = '1FpqQn'::text) AND (t.txid = s.txid)))
#         Rows Removed by Join Filter: 71144493
#         ->  Nested Loop  (cost=0.00..1490.91 rows=118200 width=15) (actual time=0.078..38.920 rows=118200 loops=1)
#               ->  Seq Scan on entree e  (cost=0.00..9.91 rows=591 width=11) (actual time=0.041..1.013 rows=591 loops=1)
#               ->  Materialize  (cost=0.00..4.00 rows=200 width=4) (actual time=0.000..0.021 rows=200 loops=591)
#                     ->  Seq Scan on transfert t  (cost=0.00..3.00 rows=200 width=4) (actual time=0.022..0.072 rows=200 loops=1)
#         ->  Materialize  (cost=0.00..13.03 rows=602 width=11) (actual time=0.000..0.051 rows=602 loops=118200)
#               ->  Seq Scan on sortie s  (cost=0.00..10.02 rows=602 width=11) (actual time=0.021..0.192 rows=602 loops=1)
# Planning Time: 0.276 ms
# Execution Time: 18981.416 ms
#(12 lignes)


EXPLAIN ANALYZE WITH tab AS (
    (SELECT t.txid FROM entree e, transfert t
    WHERE e.txid = t.txid AND e.adresseid = '1FpqQn')
    UNION
    (SELECT t.txid FROM sortie s, transfert t
    WHERE s.txid = t.txid AND s.adresseid = '1FpqQn')
)
SELECT COUNT(*) FROM tab;
                                                            QUERY PLAN                                                             
#-----------------------------------------------------------------------------------------------------------------------------------
# Aggregate  (cost=31.03..31.04 rows=1 width=8) (actual time=0.716..0.720 rows=1 loops=1)
#   ->  HashAggregate  (cost=30.58..30.78 rows=20 width=4) (actual time=0.705..0.713 rows=19 loops=1)
#         Group Key: t.txid
#         Batches: 1  Memory Usage: 24kB
#         ->  Append  (cost=11.49..30.53 rows=20 width=4) (actual time=0.333..0.695 rows=20 loops=1)
#               ->  Hash Join  (cost=11.49..15.02 rows=8 width=4) (actual time=0.332..0.401 rows=8 loops=1)
#                     Hash Cond: (t.txid = e.txid)
#                     ->  Seq Scan on transfert t  (cost=0.00..3.00 rows=200 width=4) (actual time=0.046..0.077 rows=200 loops=1)
#                     ->  Hash  (cost=11.39..11.39 rows=8 width=4) (actual time=0.249..0.249 rows=8 loops=1)
#                           Buckets: 1024  Batches: 1  Memory Usage: 9kB
#                           ->  Seq Scan on entree e  (cost=0.00..11.39 rows=8 width=4) (actual time=0.085..0.232 rows=8 loops=1)
#                                 Filter: ((adresseid)::text = '1FpqQn'::text)
#                                 Rows Removed by Filter: 583
#               ->  Hash Join  (cost=11.68..15.21 rows=12 width=4) (actual time=0.216..0.288 rows=12 loops=1)
#                     Hash Cond: (t_1.txid = s.txid)
#                     ->  Seq Scan on transfert t_1  (cost=0.00..3.00 rows=200 width=4) (actual time=0.012..0.042 rows=200 loops=1)
#                     ->  Hash  (cost=11.53..11.53 rows=12 width=4) (actual time=0.174..0.175 rows=12 loops=1)
#                           Buckets: 1024  Batches: 1  Memory Usage: 9kB
#                           ->  Seq Scan on sortie s  (cost=0.00..11.53 rows=12 width=4) (actual time=0.024..0.156 rows=12 loops=1)
#                                 Filter: ((adresseid)::text = '1FpqQn'::text)
#                                 Rows Removed by Filter: 590
# Planning Time: 2.081 ms
# Execution Time: 12.120 ms
#(23 lignes)

EXPLAIN ANALYZE SELECT COUNT(*) FROM transfert t
WHERE EXISTS (SELECT * FROM entree e WHERE e.txid = t.txid AND e.adresseid = '1FpqQn')
OR EXISTS (SELECT * FROM sortie s WHERE s.txid = t.txid AND s.adresseid = '1FpqQn');

#                                                    QUERY PLAN                                                     
#-------------------------------------------------------------------------------------------------------------------
# Aggregate  (cost=3321.38..3321.39 rows=1 width=8) (actual time=0.478..0.480 rows=1 loops=1)
#   ->  Seq Scan on transfert t  (cost=0.00..3321.00 rows=150 width=0) (actual time=0.413..0.472 rows=19 loops=1)
#         Filter: ((hashed SubPlan 2) OR (hashed SubPlan 4))
#         Rows Removed by Filter: 181
#         SubPlan 2
#           ->  Seq Scan on entree e  (cost=0.00..11.39 rows=8 width=4) (actual time=0.041..0.153 rows=8 loops=1)
#                 Filter: ((adresseid)::text = '1FpqQn'::text)
#                 Rows Removed by Filter: 583
#         SubPlan 4
#           ->  Seq Scan on sortie s  (cost=0.00..11.53 rows=12 width=4) (actual time=0.020..0.140 rows=12 loops=1)
#                 Filter: ((adresseid)::text = '1FpqQn'::text)
#                 Rows Removed by Filter: 590
# Planning Time: 0.804 ms
# Execution Time: 1.186 ms
#(14 lignes)