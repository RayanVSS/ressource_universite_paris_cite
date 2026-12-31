-- Schéma relationnel :
-- Livre (id, titre, editeur)
-- Auteur (id, nom)
-- Auteurs (id_livre, id_auteur)
-- Client (id, nom, adresse) 
-- Abonne (id_client, num_carte)
-- EmpruntT (id_copie, debut, id_client, fin, commentaire) -- emprunts terminés
-- Copie (id, etagere, id_livre) -- copies des livres
-- CopieE (id_copie, id_client, debut) -- copies empruntées
-- CopieD (id_copie) -- copies disponibles


\! echo Requete 1
-- Les identifiants et positions de toutes le copies disponibles de “Foundations of Databases”

select id_copie, etagere 
from CopieD, Copie, Livre
where CopieD.id_copie = Copie.id
and Copie.id_livre  = Livre.id
and titre = 'Foundations of Databases';

\! echo Requete 2
-- Les durées (en jours) des emprunts terminés du livre “Foundations of Databases”

select E.fin - E.debut
from EmpruntT E, Copie C, Livre L
where E.id_copie = C.id 
and C.id_livre = L.id
and titre = 'Foundations of Databases';



\! echo Requete 3
-- Les clients abonnés qui ont terminés tous leur emprunts (exclure les abonnés qui n'ont jamais fait d'emprunt)
select A.id_client
from Abonne A, EmpruntT
where A.id_client = EmpruntT.id_client
and not exists (
	select * 
	from CopieE
	where id_client = A.id_client
);



\! echo Requete 4
-- Les clients qui ont emprunté (emprunt courant ou passé) tous les livres d’un même auteur

select distinct C.id
from Client C, Auteur A
where not exists (
	select * 
	from Auteurs
	where id_auteur = A.id
	and id_livre not in (
		select id_livre
		from EmpruntT, Copie 
		where id_copie = Copie.id
		and id_client = C.id
		union
		select id_livre
		from CopieE, Copie
		where id_copie = id
		and id_client = C.id
	)
);



\! echo Requete 5
-- Les titres des livres qui ont été empruntés dans le passé à un seul client (possiblement plusieurs fois).

select distinct titre
from Livre, Copie, EmpruntT E
where Copie.id_livre =Livre.id
and E.id_copie = Copie.id
and not exists (
	select * 
	from EmpruntT, Copie
	where id_copie = id
	and id_livre = Livre.id
	and id_client <> E.id_client
);
 
\! echo Requete  6
-- Tous les intervalles de temps (en jours) écoulés entre deux emprunts consécutifs (terminés) de 
-- la copie 3 

select E2.debut - E1.debut
from EmpruntT E1, EmpruntT E2
where E1.id_copie = E2.id_copie
and E1.id_copie = 3
and E1. debut < E2.debut
and not exists (
	select *
	from EmpruntT E3
	where E3.id_copie = 3
	and E3.debut > E1.debut
	and E3.debut < E2.debut
);


\! echo Requete 7
-- Une requête booléenne qui renvoie 1 si les copies empruntées et les copies disponibles 
-- partitionnent l’ensemble des copies de livre. Sinon, la requête renvoie 0.

select not exists (
	-- ici je selectionne les violations de la contrainte
	-- (le fait que les id de CopieE et CopieD sont aussi dans Copie est garanti par la
	-- clef etrangere)
	select id
	from Copie
	where id NOT IN (
		select id_copie
		from CopieE
		union
		select id_copie
		from CopieD
	)
	union
	select CopieE.id_copie 
	from CopieE, CopieD
	where CopieE.id_copie = copieD.id_copie
) as resultat;
	



-- \! echo Requete 8
-- Une requête booléenne qui renvoie 1 si chaque copie de livre à chaque instant est 
-- concernée par au plus un emprunt (passé ou courant). Sinon, la requête renvoie 0.

select not exists (
	select E1.id_copie
	from EmpruntT E1, EmpruntT E2
	where E1.id_copie = E2.id_copie
	and E2.debut > E1.debut
	and E2.debut < E1.fin
	union
	select E.id_copie 
	from EmpruntT E, CopieE C
	where E.id_copie = C.id_copie
	and E.fin > C.debut	
) as resultat;

