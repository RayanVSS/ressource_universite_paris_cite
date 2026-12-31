let rec aux_range n c =
  if c <= n then 
    UnDePlus(c, aux_range n (c + 1))
  else
    Aucun

let range n = aux_range n 2
    
    

let rec aux_filter f l = 
  match l with
  | Aucun -> Aucun
  | UnDePlus(x, x') -> UnDePlus(f x, aux_filter f x')

let filter f l = aux_filter (fun f -> f) l
  