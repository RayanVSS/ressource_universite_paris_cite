type 'a stack = ('a cell) ref
and 'a cell = Empty | Cons of 'a * 'a stack
  
let make_empty = ref Empty
    
let push pile el =
  let new_cell = ref (Cons (el, !pile)) in
  pile:= new_cell
    
let peek s =
  match !s with
  | Empty -> None
  | Cons (x, _) -> Some x
                     
let pop s =
  match !s with
  | Empty -> None
  | Cons (x, tl) -> s := tl; Some x 
        
let add_bottom s x =
  let new_cell = Cons (x, !s) in
  let rec replace_last = function
    | {contents=Cons (_, tl)} as c -> replace_last tl; ()
    | c -> c := new_cell
  in
  replace_last s




