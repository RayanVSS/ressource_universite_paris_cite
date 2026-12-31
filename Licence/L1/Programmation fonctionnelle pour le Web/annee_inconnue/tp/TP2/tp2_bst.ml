let bst_empty = Leaf

let bst_is_empty arbre = arbre = Leaf 

let bst_singleton element = Node (Leaf,element,Leaf)

let rec bst_add element tree = 
  match tree with
  | Leaf -> Node(Leaf, element, Leaf)
  | Node (left,value,right) -> 
      if value <= element 
      then
        Node (left, value, bst_add element right) 
      else
        Node (bst_add element left, value,right)
          

let rec bst_is_correct tree = 
  let rec find_max tree = 
    match tree with
    | Node(left, value, right) -> 
        if right = Leaf 
        then value 
        else (find_max right) 
  in 
  let rec find_min tree = 
    match tree with
    | Node(left,value,right) -> 
        if left = Leaf 
        then value 
        else find_min left
  in
  match tree with
  | Leaf -> true
  | Node(left,value,right) -> 
      match left,right with
      | Leaf, Leaf -> true
      | Leaf, x  -> value <= (find_min x) && bst_is_correct x  
      | y, Leaf -> value >= (find_max y) && bst_is_correct y
      | y, x -> value >= (find_max y) 
                && value <= (find_min x) 
                && bst_is_correct y 
                && bst_is_correct x 
                
                
let rec bst_length tree = 
  match tree with
  | Leaf -> 0
  | Node(left,value,right) -> 
      match left,right with
      | Leaf,Leaf -> 1
      | x,y -> (bst_length x) + (bst_length y) + 1

let rec bst_height tree = 
  match tree with 
  | Leaf -> 0 
  | Node(left,value,right) -> 
      match left,right with
      | Leaf,Leaf -> 1
      | x,y ->  
          if (bst_height x) > (bst_height y) 
          then 1 + (bst_height x) 
          else 1 + (bst_height y) 

let rec bst_mem element tree = 
  match tree with
  | Leaf -> false
  | Node(left,value,right) -> 
      match left,right with
      | Leaf,Leaf -> value = element 
      | x,y -> (bst_mem element x) || (bst_mem element y)

let rec bst_for_all p tree = 
  match tree with
  | Leaf -> true
  | Node(left,value,right) -> 
      match left,right with
      | Leaf,Leaf -> p value
      | x,y -> (p value) && (bst_for_all p x) && (bst_for_all p y)

let rec bst_exists p tree = 
  match tree with
  | Leaf -> false
  | Node(left,value,right) -> 
      match left,right with
      | Leaf,Leaf -> p value
      | x,y -> (p value) || (bst_for_all p x) || (bst_for_all p y)

               
let rec bst_to_list tree = 
  match tree with
  | Leaf -> []
  | Node(left, value, right) -> (bst_to_list left) @ [value] @ (bst_to_list right)

                                                               
let rec bst_fold f tree acc =
  match tree with
  | Leaf -> acc
  | Node(left, value, right) -> bst_fold f right (f value (bst_fold f left acc))
      
                                  
          





