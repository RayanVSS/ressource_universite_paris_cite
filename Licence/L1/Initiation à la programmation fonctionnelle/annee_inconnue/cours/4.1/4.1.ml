
let add c1 c2 = 
  match c1, c2 with
  |{ re = a1; im = b1}, { re = a2; im = b2} -> { re = a1 +. a2; im = b1 +. b2}
                                               
                                               
let mult c1 c2 = 
  match c1, c2 with
  |{ re = a1; im = b1}, { re = a2; im = b2} -> { re = (a1 *. a2) -. (b1 *. b2); im = (b1 *. a2) +. (a1 *. b2)} 
                                               
                                               
let string_of_complex c = 
  match c with
  | {re = 0.; im = 0.} -> "0." 
  | {re = 0.; im} -> "i * " ^ string_of_float(im)
  | {re; im = 0.} -> string_of_float(re)
  | {re; im} -> string_of_float(re) ^ " + i * " ^ string_of_float(im)