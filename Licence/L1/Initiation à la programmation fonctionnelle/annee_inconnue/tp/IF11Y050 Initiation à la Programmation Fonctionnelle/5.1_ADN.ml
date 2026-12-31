let rec position p s = 
  if p < 0 then true 
  else
    match (String.get s p) with
    | 'A' | 'C' | 'G' | 'T' -> position (p-1) s
    | _ -> false 
      
let rec is_dna s = position ((String.length s) - 1) s
    
  
let rec complement_aux s p = 
  if p < 0 then ""
  else
    match  (String.get s p) with
    | 'A' -> complement_aux s (p-1) ^ "T"
    | 'T' -> complement_aux s (p-1) ^ "A"
    | 'G' -> complement_aux s (p-1) ^ "C"
    | 'C' -> complement_aux s (p-1) ^ "G"
               
let complement s = complement_aux s ((String.length s) - 1)
               
    
let rec first_stop_aux s p = 
  if p + 2 > ((String.length s )- 1)
  then String.length s
  else
    match (String.get s p , String.get s (p + 1) , String.get s (p + 2)) with
    |('T', 'A', 'A')
    |('T', 'A', 'G')
    |('T', 'G', 'A') -> p
    |_ -> first_stop_aux s (p + 1)
      

let first_stop s = first_stop_aux s 0