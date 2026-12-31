-- a) Quels sont les acheteurs (prénom, nom) dont au moins  un désir peut être satisfait? (produits correspondant à leurs attentes et en stock) */

select distinct prenom, nom 
from desir natural join modele natural join acheteur
where stock > 0;

-- b) Quels sont les acheteurs dont tous les désirs ne peuvent être exaucés?

--select  prenom, nom 
--from (acheteur natural join desir) 
--     left outer join modele 
--     on (modele.createur = desir.createur and  modele.type = desir.type 
--          and modele.taille = acheteur.taille )
--where ref IS NULL
--union
--select  prenom, nom 
--from desir natural join modele natural join acheteur
--where stock = 0;

select  prenom, nom 
from acheteur natural join desir
     natural left join modele 
where ref IS NULL
union
select  prenom, nom 
from desir natural join modele natural join acheteur
where stock = 0;

-- ou 

select  prenom, nom 
from acheteur natural join desir
where (createur, type, taille) not in 
      (select createur, type, taille 
       from modele)
union
select  prenom, nom 
from desir natural join modele natural join acheteur
where stock = 0;


-- ou

select distinct  prenom, nom 
from acheteur A natural join desir D
where not exists 
  (select  *
   from modele 
   where stock > 0
      and createur = D.createur
      and type = D.type
      and taille = A.taille
   );

-- c) Quels sont les acheteurs (prénom, nom) dont aucun  désir ne peut être satisfait?
select prenom, nom
from acheteur
where (prenom, nom) not in (select distinct prenom, nom
                            from desir natural join
			         modele natural join acheteur
			    where stock > 0);

-- d) Quels sont les créateurs que tous les acheteurs apprécient? (sans utiliser \texttt{COUNT})
select createur
from desir D
where not exists
   (select *
    from acheteur
    where (nom, prenom, D.createur) NOT IN
                (select nom, prenom, createur
		 from acheteur NATURAL JOIN desir)
   );

--alternative ?

select createur
from desir D
where NOT EXISTS( (select nom, prenom from acheteur)
                  except
                  (select nom, prenom from desir where createur = D.createur )
		  );




-- e)
/*Le magasin décide de supprimer les références dont le créateur n'intéresse personne.
Exécutez le {\tt DELETE} correspondant.
*/
delete from modele
where createur  NOT IN (select createur from desir);

 
-- f) Quels sont les articles référencés qui n'ont aucune chance de se vendre?
select *
from modele
where (createur, type, taille)
NOT IN (select  createur, type, taille
         from acheteur natural join desir);

-- g) Il y a une faute à Lagerfeld (et pas LaguerFeld), corrigez la base.

update modele set createur = 'Lagerfeld'
where createur = 'LaguerFeld';
update desir set createur = 'Lagerfeld'
where createur = 'LaguerFeld';

-- h) Donnez pour chaque créateur le nombre d'admiratrices correspondant.


-- ATTENTION requete fausse!!
select createur, count(*)
from desir 
group by createur;


-- BONNE SOLUTION
select createur, count(*)
from (select distinct nom, prenom, createur
      from desir) as S
group by createur;

-- i) On suppose que chaque acheteur ne veut qu'un modèle de chaque sorte. Quels sont les triplets (createur, type, taille) pour lesquels le nombre de modèles en stock n'est pas suffisant?
select distinct createur, type, taille 
from modele M 
where 
  stock < (
    select demande 
    from (
      select createur, type, taille, count(*) as demande 
      from acheteur A natural join desir D
      group by createur, type, taille
    ) B 
    where B.createur = M.createur and B.type = M.type and B.taille = M.taille 
  );

--alternative

with demande( createur, type, taille, demande ) as (
             select createur, type, taille, count(*) as demande 
     	     from acheteur A natural join desir D
             group by createur, type, taille )
select distinct createur, type, taille
from modele natural join demande
where stock < demande;




-- j) Définissez une vue qui donne pour chaque acheteur (nom, prénom) les produits qu'il désire et qui sont référencés (référence, stock).
drop view if exists achat cascade;
create view achat as 
select distinct M.ref, D.*, M.taille, M.stock 
from desir D natural join modele M natural join acheteur;

-- k) Donnez la référence de l'article présentant le plus grand déficit entre le stock et le nombre de demandes.

drop view if exists B,sd cascade;
CREATE VIEW B AS
select createur, type, taille, count(*) as demande 
from achat 
group by createur, type, taille;

CREATE VIEW sd AS
select  ref, stock, demande 
from modele natural join B;

select ref  
from sd
where stock-demande = (select min(stock-demande) from sd);

-- l) Donnez pour chaque créateur son article le plus demandé.

DROP VIEW IF EXISTS demande cascade;
CREATE VIEW demande AS
SELECT createur, type, COUNT(*) AS n
FROM desir
GROUP BY createur, type;

DROP VIEW IF EXISTS demandemax cascade;
CREATE VIEW demandemax AS
SELECT createur, MAX(n) AS m
FROM demande
GROUP BY createur;

SELECT createur,type
FROM demande NATURAL JOIN demandemax
WHERE n = m;


---   même chose sans vues
with demande( createur, type, n ) as
 (SELECT createur, type, COUNT(*) 
  FROM desir
  GROUP BY createur, type ),
demandemax( createur, m) as
 ( SELECT createur, MAX(n) AS m
   FROM demande
   GROUP BY createur
 )
SELECT createur, type
FROM demande NATURAL JOIN demandemax
WHERE n = m;
 


-- m) Donnez pour chaque créateur ses plus grands admirateurs.

DROP VIEW IF EXISTS admiration cascade;
CREATE VIEW admiration AS
SELECT prenom, nom, createur, COUNT(*) AS a
FROM desir
GROUP BY prenom, nom, createur;

DROP VIEW IF EXISTS admirationmax cascade;
CREATE VIEW admirationmax AS
SELECT createur, MAX(a) AS b
FROM admiration
GROUP BY createur;

SELECT createur, prenom, nom 
FROM admiration NATURAL JOIN admirationmax
WHERE a = b;


--même chose sans vues
with  admiration( prenom, nom, createur, a)
as    (SELECT prenom, nom, createur, COUNT(*) 
       FROM desir
       GROUP BY prenom, nom, createur),
admirationmax( createur, b) as
      (SELECT createur, MAX(a) AS b
       FROM admiration
       GROUP BY createur)
SELECT createur, prenom, nom 
FROM admiration NATURAL JOIN admirationmax
WHERE a = b;




-- n)  Donnez pour chaque acheteur le montant de son budget si il achète tout ce
-- qu'il désire et qui existe dans le stock.

SELECT acheteur.prenom, acheteur.nom, COALESCE(SUM(prix),0)
FROM acheteur LEFT JOIN (desir NATURAL JOIN modele)
ON acheteur.prenom = desir.prenom AND acheteur.nom = desir.nom AND acheteur.taille = modele.taille
WHERE stock != 0 OR stock IS NULL
GROUP BY acheteur.prenom,acheteur.nom;

--même chose ???
SELECT acheteur.prenom, acheteur.nom, COALESCE(SUM(prix),0) as budget
FROM acheteur natural left JOIN (desir NATURAL JOIN modele) 
WHERE stock > 0  OR stock IS NULL
GROUP BY prenom, nom;
