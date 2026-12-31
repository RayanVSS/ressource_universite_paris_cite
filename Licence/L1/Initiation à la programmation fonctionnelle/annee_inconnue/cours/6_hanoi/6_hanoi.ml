let move t1 t2 = let p1 = match t1 with
    | L -> "gauche"
    | M -> "milieu"
    | R -> "droite"  
  in let p2 = match t2 with
      | L -> "gauche"
      | M -> "milieu"
      | R -> "droite" ; 
  in print_string (p1 ^ " -> " ^ p2); 
  print_newline ();;

let tower3 () = 
  move L R;
  move L M;
  move R M;
  move L R;
  move M L;
  move M R;
  move L R;; 

let rec solve_tower_aux n t1 t2 t3 = match n with
  | 0 -> ()
  | _ -> (solve_tower_aux (n-1) t1 t3 t2;
          move t1 t3;
          solve_tower_aux (n-1) t2 t1 t3)

let solve_tower n = solve_tower_aux n L M R

  