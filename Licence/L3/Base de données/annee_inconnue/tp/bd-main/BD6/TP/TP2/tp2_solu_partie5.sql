
 \! echo Requête 5.1:

DELETE FROM tournois
WHERE tid NOT IN (SELECT tournois FROM matchs);

  \! echo Requête 5.2:
DELETE FROM equipes
WHERE eid NOT IN (SELECT eid FROM participation);

 \! echo Requête 5.3:
 --DELETE 
 --FROM participation
 --WHERE EXISTS(SELECT *  FROM equipes AS e, tournois AS t
 --				WHERE e.pays = 'Afrique du Sud' AND (t.annee = 1987 OR t.annee = 1991)
 --					AND e.eid = participation.eid AND t.tid = participation.tid);  
 
 --- ou ---
 DELETE FROM participation
 WHERE tid IN (SELECT tid
               from tournois
	       WHERE annee=1987 or annee = 1991)
      AND  eid IN (SELECT eid
                   from equipes
		   WHERE pays = 'Afrique de Sud') ;
 
 \! echo Requête 5.4:
 SELECT m.tournois, m.mid
 FROM matchs AS m
 ORDER BY m.tournois;
 
 INSERT INTO matchs (tournois, gagnant, perdant, tour) VALUES (7,1,2,'finale');
 INSERT INTO matchs (tournois, gagnant, perdant, tour) VALUES (7,2,3,'finale');
