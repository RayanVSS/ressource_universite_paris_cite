\! echo Requête 1. 
--  Les vols avec au moins un arrêt, avec leur aéroport de départ et d’arrivée

select Arret.num_vol, aero_dep, aero_arr 
from Arret, Type_Vol 
where Arret.num_vol = Type_Vol.num_vol;





\! echo Requête 2 
-- Les vols qui au moins une fois sont arrivés en retard par rapport à l’horaire prévu

select Type_Vol.num_vol 
from Vol_Effectue, Type_Vol
where Vol_Effectue.num_vol =Type_Vol.num_vol
and h_arr > hp_arr;




	
\! echo Requête 3 
-- Les vols directs de “Paris” à “New York” du “20/1/2016” où il y a encore de la place

select F.num_vol 
from Vol_Futur AS F, Type_Vol AS T, Aeroport Ad, Aeroport Aa
where  F.num_vol = T.num_vol
and aero_dep =Ad.code_aero
and aero_arr = Aa.code_aero
and Ad.ville = 'Paris'
and Aa.ville = 'New York'
and dat ='2016/01/20'
and places >0;




\! echo Requête 4 
-- Les solutions de vols  avec exactement une escale pour aller de “Paris” à “New York” 
-- le “20/1/2016”. Une solution de vol est un couple (premier vol, deuxième vol) ayant 
-- lieu à la même date, tels que le premier vol arrive à l'aéroport de départ du deuxième, 
-- avec une escale d’au moins 1h. De plus sur les deux vols il doit rester des places.
-- Attention : un arrêt n’est pas une escale. On ignorera les escales à cheval entre 
-- deux dates, par simplicité
select F1.num_vol, F2.num_vol
from Vol_Futur F1, Vol_Futur F2, Type_Vol T1, Type_Vol T2, Aeroport A1, Aeroport A2
where T1.num_vol = F1.num_vol 
and T2.num_vol = F2.num_vol
and T1.aero_dep = A1.code_aero
and T2.aero_arr = A2. code_aero
and A1.ville  = 'Paris'
and A2.ville = 'New York'
and F1.dat = F2.dat
and F1.dat = '2016/01/20' 
and T1.aero_arr = T2.aero_dep
and T2.hp_dep - T1.hp_arr > '01:00'
and F1.places >0
and F2.places >0;





\! echo Requête 5 
-- Les couples de villes connectées par au moins un vol sans arrêt

select distinct Ad.ville, Aa.ville
from Type_Vol T, Aeroport Ad, Aeroport Aa
where T.aero_dep = Ad.code_aero
and T.aero_arr = Aa.code_aero
and T.num_vol NOT IN (
	select num_vol
	from Arret
);




\! echo Requête 6 
-- Les vols avec exactement un arrêt, avec leur aéroport de départ et d’arrivée

select T.num_vol, T.aero_dep, T.aero_arr 
from Arret AS A, Type_Vol AS T
where A.num_vol = T.num_vol
and  not exists (
	select *
	from Arret
	where num_vol = T.num_vol
	and code_aero <> A.code_aero
);




\! echo Requête 7 
-- Les couples de villes (V1, V2) connectées par un vol direct de V1 à V2, 
-- mais telles que tous les vols directs prévus le “20/01/2016” de V1 à V2 sont pleins

select distinct A1.ville, A2.ville
from Type_Vol, Aeroport A1, Aeroport A2
where Type_Vol.aero_dep=A1.code_aero 
and Type_Vol.aero_arr = A2.code_aero
and NOT exists (
	select * 
	from Vol_Futur F, Type_Vol T, Aeroport Ad, Aeroport Aa
	where F.num_vol =T.num_vol
	and T.aero_dep = Ad.code_aero
	and T.aero_arr = Aa.code_aero 
	and Ad.ville = A1.ville
	and Aa.ville = A2.ville
	and dat = '2016/01/20'
	and places >0
);





\! echo Requête 8 
-- Les noms des aéroports intéressés uniquement par des vols internationaux (départ, arrivée ou arrêt)

select nom
from Aeroport A
where not exists (
	select num_vol 
	from Type_Vol
	where (aero_dep = A.code_aero or aero_arr= A.code_aero)
	and international = false
	union
	select Type_Vol.num_vol
	from Arret, Type_Vol
	where Arret.num_vol = Type_Vol.num_vol
	and Arret.code_aero = A.code_aero
	and international = false
);




	
\! echo Requête 9 
-- Les vols qui sont partis toujours en retard
select distinct num_vol 
from Vol_Effectue V
where not exists (
	select *
	from Vol_Effectue, Type_Vol
	where Vol_Effectue.num_vol = V.num_vol
	and Vol_Effectue.num_vol = Type_Vol.num_vol
	and h_dep <= hp_dep
);





\! echo Requête 10 
-- Les aéroports où s'arrêtent tous les vols internationaux à destination de Sidney 

select code_aero, nom
from Aeroport A
where not exists (
	select *
	from Type_Vol, Aeroport
	where international =true
	and aero_arr = code_aero
	and ville = 'Sydney'
	and num_vol not in (
		select num_vol
		from Arret Ar 
		where Ar.code_aero = A.code_aero
	)
);
		
		
		
		
	
\! echo Requête 11 
-- Les couples de vols qui ont le même ensemble d’arrêts (pas forcement aux mêmes horaires)

select A1.num_vol, A2.num_vol
from Arret A1, Arret A2
where A1.num_vol < A2.num_vol
and not exists (
	select code_aero
	from Arret
	where num_vol = A1.num_vol
	and code_aero not in (
		select code_aero
		from Arret
		where num_vol = A2.num_vol
	)
)
and not exists (
	select code_aero
	from Arret
	where num_vol = A2.num_vol
	and code_aero not in (
		select code_aero
		from Arret
		where num_vol = A1.num_vol
	)
);





\! echo Requête 11  alternative

select A1.num_vol, A2.num_vol
from Arret A1, Arret A2
where A1.num_vol < A2.num_vol
and not exists (
	select code_aero
	from Arret
	where (num_vol = A1.num_vol or num_vol = A2.num_vol)
	and code_aero not in (
		-- le arrets en commun entre A1.num_vol et A2.num_vol
		select A3.code_aero
		from Arret A3, Arret A4
		where A3.code_aero = A4.code_aero
		and A3.num_vol = A1.num_vol
		and A4.num_vol = A2.num_vol
	)
)
 





































