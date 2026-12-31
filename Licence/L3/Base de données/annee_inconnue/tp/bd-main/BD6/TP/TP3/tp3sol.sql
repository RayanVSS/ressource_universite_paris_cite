1.2:

=> INSERT INTO matchs (tournois, gagnant, perdant, tour) VALUES (8,4,2,'demi-finale');
INSERT 0 1

1.3:

=> INSERT INTO tournois (nom,annee,pays) VALUES ('Coupe du Monde',1970,'Neverland');
ERROR:  duplicate key value violates unique constraint "tournois_pkey"
DETAIL:  Key (tid)=(1) already exists.

=> INSERT INTO tournois VALUES (9,'Coupe du Monde',1970,'NeverLand');
INSERT 0 1

1.5:

create table joueurs (
       jid serial primary key,
       nom text,
       prenom text,
       dateDeNaissance text,
       nationalite text
);

1.7:

create table joueurEquipes (
       jid integer,
       eid integer,
       PRIMARY KEY (jid, eid),
       FOREIGN KEY (jid) REFERENCES joueurs(jid),
       FOREIGN KEY (eid) REFERENCES equipes(eid)
);

1.9:

=> INSERT INTO joueurEquipes VALUES (1,30);
ERROR:  insert or update on table "joueurequipes" violates foreign key constraint "joueurequipes_eid_fkey"
DETAIL:  Key (eid)=(30) is not present in table "equipes".

1.10:

=> delete from equipes where nom like 'All Blacks';
ERREUR:  UPDATE ou DELETE sur la table « equipes » viole la contrainte de clé étrangère « matchs_gagnant_fkey » de la table « matchs »
DÉTAIL : La clé (eid)=(1) est toujours référencée à partir de la table « matchs ».

1.11:

=> alter table matchs drop constraint matchs_gagnant_fkey , add constraint matchs_gagnant_fkey foreign key (gagnant) references equipes(eid) on delete cascade;
ALTER TABLE

1.12:

=> alter table matchs drop constraint matchs_perdant_fkey , add constraint matchs_perdant_fkey foreign key (perdant) references equipes(eid) on delete cascade;
ALTER TABLE

=> alter table matchs drop constraint matchs_tournois_fkey , add constraint matchs_tournois_fkey foreign key (toujours) references tournois(tid) on delete cascade;
ALTER TABLE

=> alter table participation drop constraint participation_tid_fkey , add constraint participation_tid_fkey foreign key (tid) references tournois(tid) on delete cascade;
ALTER TABLE

=> alter table participation drop constraint participation_eid_fkey , add constraint participation_eid_fkey foreign key (eid) references equipes(eid) on delete cascade;
ALTER TABLE

=> alter table joueurEquipes drop constraint joueurEquipes_eid_fkey , add constraint joueurEquipes_eid_fkey foreign key (eid) references equipes(eid) on delete cascade;
ALTER TABLE

=> alter table joueurEquipes drop constraint joueurEquipes_jid_fkey , add constraint joueurEquipes_jid_fkey foreign key (jid) references joueurs(jid) on delete cascade;
ALTER TABLE

1.13:

=> delete from joueurs where nationalite='Italiens';
DELETE 0

1.14:

=> delete from joueurs where jid IN (select eid from equipes where pays like '%talie');
