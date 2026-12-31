
let eval_poly l x = 
  match l with
  | Aucun -> 0
  | UnDePlus(e, l') -> e + x*(fold_right (fun a acc  -> a + x * acc) l' 0)
                             
let rec add_poly p1 p2 = 
  match p1, p2 with
  | Aucun, Aucun -> Aucun
  | Aucun, UnDePlus(x, x') -> UnDePlus(x, x')
  | UnDePlus(x, x'), Aucun -> UnDePlus(x, x')
  | UnDePlus(x, x'), UnDePlus(y, y') -> UnDePlus(x + y, add_poly x' y')
                                          
(*                                                               *)
let mult_int x p = map (fun e -> e * x) p
    
    
let mult_var p = 
  match p with 
  | Aucun -> Aucun
  | UnDePlus(x, x') -> UnDePlus(0, UnDePlus(x, x'))
        
                         

let rec mult_poly p1 p2 = 
  match p1 with
  | Aucun -> Aucun 
  | UnDePlus(x, y) -> add_poly (mult_int x p2) (mult_poly y (mult_var p2))
                         
                         (*                 
let rec mult_poly p1 p2 = 
  match p1, p2 with
| Aucun, Aucun -> Aucun 
| Aucun, UnDePlus(x, x') -> UnDePlus(x, UnDePlus(0, mult_poly Aucun x'))
| UnDePlus(x, x'), Aucun -> UnDePlus(x, UnDePlus(0, mult_poly Aucun x'))
| UnDePlus(x, x'), UnDePlus(y, y') -> UnDePlus(x*y, UnDePlus(0, mult_poly x' y'))
                                      *)