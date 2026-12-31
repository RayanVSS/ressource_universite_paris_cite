#Exercice 2 requête 7 : La liste des séries, avec pour chacune
#son nom et le titre de son épisode le mieux noté en moyenne.

WITH X as (
			Select nom, idS, titre, AVG(note) as nb
			FROM (regarde NATURAL JOIN episode) as J, Serie S
			WHERE J.idS=S.idS
			GROUP BY nom, idS, idE, titre
			)
SELECT X.nom, X.titre FROM X
WHERE X.nb = (SELECT MAX(Y.nb) 
					FROM X as Y
					WHERE X.idS=Y.idS);



WITH X as (
			Select nom, titre, idS, AVG(note) as nb
			FROM (regarde NATURAL JOIN episode) as J, Serie S
			WHERE J.idS=S.idS
			GROUP BY nom, titre, idE, idS
			)
SELECT X.nom, X.titre FROM X
WHERE X.nb >=ALL (SELECT Y.nb 
					FROM X as Y
					WHERE X.idS=Y.idS);