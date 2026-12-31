drop table if exists Vols;
drop table if exists Aeroport;

create table Aeroport (
codeaero varchar(5) primary key, 
nom varchar (30), 
ville varchar (50),
unique (nom, ville)
);
create table Vols (
numvol int primary key,  
aerodep varchar(5) not null,  
aeroarr varchar(5) not null,  
hpdep time,  
hparr time,  
international boolean,
foreign key (aerodep) references Aeroport(codeaero),
foreign key (aeroarr) references Aeroport(codeaero)
);

insert into Aeroport values ('CDG', 'Charles de Gaulle', 'Paris');
insert into Aeroport values ('MPX', 'Malpensa', 'Milan');
insert into Aeroport values ('JFK', 'JFK', 'New York');
insert into Aeroport values ('FCO', 'Roma Fiumicino', 'Rome');
insert into Aeroport values ('SYD', 'Sydney Intl Airport', 'Sydney');
insert into Aeroport values ('HKG', 'Hong Kong Intl Airport', 'Hong Kong');
insert into Aeroport values ('TLS', 'Toulouse Blagnac', 'Toulouse');


insert into Vols values (1, 'CDG', 'JFK', '08:30', '19:00', true);
insert into Vols values (2, 'CDG', 'MPX', '11:30', '13:00', true);
insert into Vols values (3, 'MPX', 'JFK', '13:40', '19:30', true);
insert into Vols values (4, 'MPX', 'JFK', '14:10', '20:30', true);
insert into Vols values (5, 'MPX', 'FCO', '7:10', '8:20', false);
insert into Vols values (6, 'MPX', 'SYD', '7:10', '8:20', true);
insert into Vols values (7, 'CDG', 'SYD', '8:00', '23:00', true);
insert into Vols values (8, 'FCO', 'JFK', '10:00', '18:00', true);
insert into Vols values (9, 'JFK', 'MPX', '9:00', '20:00', true);
insert into Vols values (10, 'SYD', 'HKG', '8:00', '15:00', true);
insert into Vols values (11, 'HKG', 'CDG', '12:00', '20:00', true);
insert into Vols values (12, 'FCO', 'HKG', '9:00', '23:00', true);
insert into Vols values (13, 'TLS', 'CDG', '9:00', '10:00', false);
insert into Vols values (14, 'TLS', 'FCO', '10:00', '12:00', true);
insert into Vols values (15, 'CDG', 'TLS', '7:00', '8:00', false);



























