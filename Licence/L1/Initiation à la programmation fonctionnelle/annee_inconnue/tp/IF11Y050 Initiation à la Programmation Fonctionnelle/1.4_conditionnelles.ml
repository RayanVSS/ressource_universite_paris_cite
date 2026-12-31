(* Question 1 *)
let phrase1 = 4;;

let phrase2 = Erreur;;

let phrase3 = Erreur;;


(* Question 2 *)
let simplifie1 x = x <= 3;;

let simplifie2 x y = x != y;;

let edt jour horaire = 
  if jour = "lundi" && 13 * 60 + 30 <= horaire && horaire < 15 * 60 + 30 then "TP"
  else if jour = "jeudi" && 8 * 60 + 30 <= horaire && horaire < 10 * 60 + 30 then "cours-TD"
  else "Rien d'intéressant";;

(* Question 3 *)

let environ t = if t / 86400 < 1 then if t / 3600 < 1 then if t / 60 < 1 then "Environ " ^ string_of_int(t) ^ " secondes" else "Environ " ^ string_of_int(t / 60) ^ " minutes" else "Environ " ^ string_of_int(t / 3600) ^ " heures" else "Environ " ^ string_of_int(t / 86400) ^ " jours";;

let environ_bonus t = if t / 86400 < 1 then if t / 3600 < 1 then if t / 60 < 1 then if t = 1 then "Environ 1 seconde" else "Environ " ^ string_of_int(t) ^ " secondes" else if t >= 60 && t < 120 then "Environ 1 minute" else "Environ " ^ string_of_int(t / 60) ^ " minutes" else if t >= 3600 && t < 3600 * 2 then "Environ 1 heure" else "Environ " ^ string_of_int(t / 3600) ^ " heures" else if t >= 86400 && t < 86400 * 2  then "Environ 1 jour" else "Environ " ^ string_of_int(t / 86400) ^ " jours";;


