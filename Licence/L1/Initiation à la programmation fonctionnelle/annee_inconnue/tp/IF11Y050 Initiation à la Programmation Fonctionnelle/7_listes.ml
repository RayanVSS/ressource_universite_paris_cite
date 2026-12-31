let hd li = 
  match li with
  |Aucun -> 0
  |UnDePlus (i, _) -> i
      
      
let tl li = 
  match li with
  |Aucun -> Aucun
  |UnDePlus (_, l) -> l
  
  
let rec length li = 
  match li with
  |Aucun -> 0
  |UnDePlus (_, l) -> 1 + length l
                            
                            
let rec sum_list li = 
  match li with
  |Aucun -> 0
  |UnDePlus (i, l) -> i + sum_list l
                        
           
let rec concat list1 list2 =
  match list1 with
  |Aucun -> list2
  |UnDePlus (i, l) -> UnDePlus(i, concat l list2)
             
                        


let rec rev l = 
  match l with
  |Aucun -> Aucun
  |UnDePlus (i, r) -> concat (rev r) (UnDePlus(i, Aucun))
                   
                        

let rec mem n l = 
  match l with
  |Aucun -> false
  |UnDePlus(i, r) -> if i = n then true else mem n r
          
          
let rec find_first n l = 
  if mem n l then 
    match l with
    |Aucun -> -1
    |UnDePlus(i, r) -> if i = n  then 0 else 1 + find_first n r 
  else -1


let rec find_last_aux n l = 
  match l with
  |UnDePlus(i, r) -> if i = n  then 0 else 1 + find_last_aux n r 

let find_last n l = if mem n l then (length l) - (find_last_aux n (rev l)) - 1 else -1


