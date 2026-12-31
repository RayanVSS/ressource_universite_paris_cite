let l3_int = 3::4::5::[]
                      
let l3_float = 3.0::4.0::5.0::[]
                      
let l3_bool = true::false::true::[]
                      
let l3_int_int = (3, 4)::(4, 5)::(5, 6)::[]
                                         
                                         
let rec length l = 
  match l with
  | [] -> 0
  | x::y -> 1 + length y
  
              
let rec map f = function
  | [] -> []
  | x::y -> f x::map f y
              
              
let rec fold_right f xs a =
  match xs with
  | [] -> a
  | x::y -> f x (fold_right f y a)
              
              
let rec fold_left f a xs =
  match xs with
  | [] -> a
  | x::y -> fold_left f (f a x) y