(* Ceci est un éditeur pour OCaml
Entrez votre programme ici, et envoyez-le au toplevel en utilisant le
bouton "Évaluer le code" ci-dessous ou [Ctrl-e]. *)

type color = Black | White
type quad = Uniform of color | Square of quad * quad * quad * quad

                                         
let shift_ccw a = match a with 
  |Uniform c -> Uniform c
  | Square (q1, q2, q3, q4) -> Square (q2, q3, q4, q1)
                        
let rec invert_quad a = match a with
  |Uniform Black -> Uniform White
  |Uniform White -> Uniform Black 
  |Square(a,b,c,d) -> Square(invert_quad(a),invert_quad(b),invert_quad(c),invert_quad(d))
                        
let rec iter base f n =
  if n = 0 then base
  else iter (f base) f (n-1)
      
let fractal n =
  let base = Square(Uniform Black, Uniform Black, Uniform Black, Uniform Black) in
  iter base (fun quad -> Square( shift_ccw(invert_quad quad), shift_ccw quad, shift_ccw quad, shift_ccw quad)) n


