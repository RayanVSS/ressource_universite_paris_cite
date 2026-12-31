(* Question 1 *)
(* ------------------------------------------------------------------------ *)

(*
let (s:int) = "toto";;

let add (x:string) = x + 1;;

let id (x:int) : string = x;;
*)

(* Question 2 *)
(* ------------------------------------------------------------------------ *)


let expr1 (x: int) (y: int) = x + y;;

let expr2 (x: int) (y: float) (f: int -> float) = (f x) +. y;;

let expr3 (x: int) (y: float) (f: float -> int -> int) (g: (int -> int) -> int -> int -> float) : float = g (f y) (f y x : int) x

let expr4 (x: int) (y: float) (f: float -> float) (g: float -> int -> int) (h: (int -> int) -> int -> float -> float) : float = h (g y) (g y x: int) (f y : float)

let expr5 (x : int) (y : string) (f : string -> int -> int) (g : int -> string) (h : (string -> int -> int) -> string -> int) = f (g x) (h f y)
