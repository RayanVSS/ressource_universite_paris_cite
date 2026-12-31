drop table if exists link;
drop table if exists trip;
drop table if exists route;

create table route (
    route_id int primary key,
    route_name varchar(60) not null,
    route_family varchar(20) not null
);

create table trip (
    trip_id int primary key,
    route_id int not null references route(route_id),
    station_from varchar(40) not null,
    station_to varchar(40) not null,
    trip_date date not null,
    passengers int not null check (passengers > 0),
    delay_min int not null check (delay_min >= 0),
    revenue int not null check (revenue >= 0)
);

create table link (
    station_from varchar(40) not null,
    station_to varchar(40) not null,
    travel_min int not null check (travel_min > 0),
    primary key (station_from, station_to)
);

insert into route values
(1, 'RER A', 'Urban'),
(2, 'RER B', 'Urban'),
(3, 'RER C', 'Urban'),
(4, 'TER Nord', 'Intercity'),
(5, 'TER Est', 'Intercity'),
(6, 'Roissy Express', 'Intercity');

insert into trip values
(101, 1, 'Chatelet', 'La Defense', '2025-03-01', 2800, 3, 18000),
(102, 1, 'La Defense', 'Chatelet', '2025-03-02', 3100, 4, 19900),
(103, 1, 'Chatelet', 'La Defense', '2025-03-03', 2950, 2, 19000),
(104, 1, 'La Defense', 'Chatelet', '2025-03-04', 3100, 3, 20000),
(201, 2, 'Chatelet', 'Gare du Nord', '2025-03-01', 2600, 1, 17000),
(202, 2, 'Gare du Nord', 'Chatelet', '2025-03-03', 3400, 7, 22500),
(203, 2, 'Chatelet', 'Gare du Nord', '2025-03-04', 3300, 2, 21800),
(301, 3, 'Chatelet', 'Versailles', '2025-03-02', 2500, 6, 16200),
(302, 3, 'Versailles', 'Chatelet', '2025-03-05', 3600, 5, 23800),
(401, 4, 'Paris Est', 'Creil', '2025-03-01', 5400, 8, 52000),
(402, 4, 'Creil', 'Paris Est', '2025-03-04', 5000, 4, 48500),
(501, 5, 'Paris Est', 'Meaux', '2025-03-02', 4600, 9, 47000),
(502, 5, 'Meaux', 'Paris Est', '2025-03-06', 4900, 3, 50000),
(601, 6, 'Chatelet', 'CDG Airport', '2025-03-01', 6100, 2, 61000),
(602, 6, 'CDG Airport', 'Chatelet', '2025-03-03', 6200, 1, 62500),
(603, 6, 'Chatelet', 'CDG Airport', '2025-03-05', 5800, 0, 59000),
(105, 1, 'Chatelet', 'La Defense', '2025-03-05', 3000, 2, 19400),
(106, 1, 'La Defense', 'Chatelet', '2025-03-06', 3180, 5, 20500),
(107, 1, 'Chatelet', 'La Defense', '2025-03-07', 2890, 1, 18800),
(204, 2, 'Gare du Nord', 'Chatelet', '2025-03-06', 3500, 6, 23000),
(205, 2, 'Chatelet', 'Gare du Nord', '2025-03-07', 3250, 2, 21600),
(206, 2, 'Gare du Nord', 'Chatelet', '2025-03-08', 3380, 3, 22200),
(303, 3, 'Chatelet', 'Versailles', '2025-03-06', 3550, 4, 23600),
(304, 3, 'Versailles', 'Chatelet', '2025-03-07', 3700, 5, 24500),
(305, 3, 'Chatelet', 'Versailles', '2025-03-08', 3400, 3, 22900),
(403, 4, 'Paris Est', 'Creil', '2025-03-06', 5450, 7, 52600),
(404, 4, 'Creil', 'Paris Est', '2025-03-07', 5150, 3, 49200),
(405, 4, 'Paris Est', 'Creil', '2025-03-08', 5050, 2, 48800),
(503, 5, 'Paris Est', 'Meaux', '2025-03-07', 5050, 4, 51200),
(504, 5, 'Meaux', 'Paris Est', '2025-03-08', 4950, 2, 50500),
(505, 5, 'Paris Est', 'Meaux', '2025-03-09', 4700, 1, 47900),
(604, 6, 'CDG Airport', 'Chatelet', '2025-03-06', 6300, 2, 63900),
(605, 6, 'Chatelet', 'CDG Airport', '2025-03-07', 6000, 3, 60600),
(606, 6, 'CDG Airport', 'Chatelet', '2025-03-08', 6150, 1, 62000);

insert into link values
('Chatelet', 'Gare du Nord', 6),
('Gare du Nord', 'St Denis', 9),
('St Denis', 'CDG Airport', 18),
('Chatelet', 'La Defense', 11),
('La Defense', 'Versailles', 14),
('Versailles', 'Massy', 16),
('Chatelet', 'Paris Est', 7),
('Paris Est', 'Meaux', 22),
('Meaux', 'CDG Airport', 20),
('Gare du Nord', 'Chatelet', 6),
('La Defense', 'Chatelet', 11),
('Paris Est', 'Chatelet', 7),
('CDG Airport', 'Chatelet', 25);
