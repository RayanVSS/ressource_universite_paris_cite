(*Question 1.*)

let rot3 (t : int * int * int) :  int * int * int = let (a, b, c) = t in c, a, b ;;

(*Question 2.*)

let annee_suivante date = let annee, mois, jour = date in let annee, mois, jour = annee + 1, mois, jour in annee, mois, jour;;

let mois_suivant date = let annee, mois, jour = date in if mois + 1 > 12 then let annee, mois, jour = annee + 1, 1, jour in annee, mois, jour else let annee, mois, jour = annee, mois + 1, jour in annee, mois, jour;;

(*Question 3.*)

let cadet (p1 : _) (p2 : _) : _ = let (name1, age1) = p1 and (name2, age2) = p2 in
  if age1 < age2 then 
    name1 
  else if age1 > age2 
  then name2 
  else
  if name1 < name2 then 
    name1 
  else name2;;

(*Question 4.*)
let tri2 p = let (pre, sec) = p in 
  if pre < sec then 
    pre, sec 
  else sec, pre;;

let tri3 p = let (a, b, c) = p in 
  let a, b = tri2(a, b) in 
  let a, c = tri2(a, c) in
  let b, c = tri2(b, c) in (a, b, c);;
(*Question 5.*)

let environ_aux (s : int) : _ = 
  if s >= 60 then
    if s >= 3600 then
      if s >= 86400 then
        ("jour", s/86400)
      else
        ("heure", s/3600)
    else
      ("minute", s/60)
  else
    ("seconde", s)

let pluriel x = let (s, n) = x in 
  match n with
  | 1 -> string_of_int(n) ^ " " ^ s
  | _ -> string_of_int(n) ^ " " ^ s ^ "s"

let environ_pluriel (s : int) : string = "Environ " ^ pluriel (environ_aux s)
