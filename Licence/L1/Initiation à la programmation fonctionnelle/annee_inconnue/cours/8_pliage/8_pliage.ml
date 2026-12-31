
let list_min l = 
  fold_right 
    min l max_int
    
let list_max l = 
  fold_right 
    max l min_int
    
    
let count_if p l = fold_right 
    (fun x acc -> if p x then 1 + acc else acc) l 0
    
let forall p l = fold_right 
    (fun x acc -> p x && acc) l true
    
let exists p l = fold_right 
    (fun x acc -> p x || acc) l false
    
    
let mem n l = exists (fun y -> n = y) l
  