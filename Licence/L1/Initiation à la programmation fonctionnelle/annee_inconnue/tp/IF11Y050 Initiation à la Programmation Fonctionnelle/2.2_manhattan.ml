(* Question 1 *)
(* ------------------------------------------------------------------------ *)


let dans_ville p = let (x, y) = p in 
  219.0 > y && 15.0 *. 3. > x && x >= 0. && y >= 0.;;

let dans_rue ((_, y) as p) = dans_ville(p) &&
                             float_of_int(int_of_float(y)) = y
       

let dans_avenue ((x,_) as p) = dans_ville(p) && 
                               float_of_int(int_of_float(x /. 3.)) = x /. 3. 
       

(*Question 2.*)
(* ------------------------------------------------------------------------ *)

let distance_intersections i1 i2 = let (x1, y1) = i1 in
  let (x2, y2) = i2 in
  (abs_float(x2 -. x1) +. abs_float(y2 -. y1))
  
    
let plus_proches_intersections p = 
  if dans_rue(p) && dans_ville(p) then
    let (x, y) = p in 
    let i1 = (ceil (float_of_int(int_of_float(x) / 3 * 3)) , y) in
    let i2 = (ceil (float_of_int(int_of_float(x) / 3 * 3)) +. 3., y) in
    let i1d = distance_intersections i1 p in
    let i2d = distance_intersections i2 p in ((i1, i1d), (i2, i2d))
  else if dans_avenue(p) && dans_ville(p) then
    let (x, y) = p in
    let i1 = (x, floor y) in
    let i2 = (x, floor (y +. 1.)) in
    let i1d = distance_intersections i1 p in
    let i2d = distance_intersections i2 p in ((i1, i1d), (i2, i2d)) 
  else
    ((p, 0.), (p, 0.))

      
      
      
let ligne_droite ((x1, y1) as p1) ((x2, y2) as p2) = x1 = x2 || y1 = y2
                                                                

(* Question 3.*)
(* ------------------------------------------------------------------------ *)

let distance x y = let (nx, _) = plus_proches_intersections x in 
  let (ny, _) = plus_proches_intersections y in 
  let a = distance_intersections nx x in
  let b = distance_intersections ny y in
  let c = distance_intersections ny nx in a +. b +. c
