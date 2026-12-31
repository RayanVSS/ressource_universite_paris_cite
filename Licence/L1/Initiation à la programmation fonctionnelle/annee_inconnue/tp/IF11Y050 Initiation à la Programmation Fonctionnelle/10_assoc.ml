let option_map f t = 
  match t with
  | None -> None
  | Some x -> Some (f x)

                
let hd_opt l = (*l est un list*) 
  match l with
  | [] -> None
  | (::)(x, y) -> Some x
                
let tl_opt l = 
  match l with
  | [] -> None
  | (::)(x, y) -> Some y
                
  
