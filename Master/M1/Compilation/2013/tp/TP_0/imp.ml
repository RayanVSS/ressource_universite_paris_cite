
(*** abstract syntax of Imp ***)

type exp = 
| Id of string 
| Int of int
| Add of exp*exp ;;

type bexp = Leq of exp*exp;;

type com = 
| Skip
| Assign of string * exp
| Seq of com * com
| Ite of  bexp * com * com
| While of bexp * com ;;

type prog = 
  Prog of com ;;

type cont = 
  Halt
| Cons of com*cont ;;


(*** memory ***)

type mem = (string*int) list;;

let rec value (m,x) = match m with 
(y,v)::m' -> if x=y then v else value(m',x)
| _ -> failwith "undefined memory";;


(* update maintains the invariant that at most one value is associated with each variable *)

let rec update(m,x,v) = match m with
[] -> [(x,v)]
| (y,v1)::m' -> if x=y then (x,v)::m'
                      else (y,v1):: update(m',x,v);;


(*** evaluator for (boolean) expressions ***)

let rec eval_exp (e,m) =
match e with
  Id(x) -> value(m,x) 
| Int(x) -> x
| Add(e1,e2) ->  let x1= eval_exp (e1,m) in let x2= eval_exp (e2,m) in x1+x2 ;;

let eval_bool (b,m) = match b with
Leq(e,e') -> let x=eval_exp(e,m) in let x'=eval_exp(e',m) in (x<=x');;


(*** evaluator for commands ***)

let rec  eval_com (s,m) = 
match s with
Skip -> m
| Assign(x,e) -> let v=eval_exp (e,m) in update(m,x,v)
| Seq(s1,s2) -> let m'= eval_com(s1,m) in eval_com(s2,m')
| Ite(b,s1,s2) -> let x=eval_bool(b,m) in 
                ( if x then eval_com(s1,m) else eval_com(s2,m))
| While(b,s1) -> let x=eval_bool(b,m) in 
                match x with 
                true -> let m'= eval_com(s1,m) in eval_com(While(b,s1),m')
                | false -> m ;;


let eval_prog (p,m) = match p with
Prog(s) -> eval_com(s,m);;


(* small step *)

let step (s,k,m) = match s with
Skip -> (match k with Cons(s',k') -> (s',k',m) | _ -> (s,k,m) ) 
| Assign(x,e) -> let v=eval_exp (e,m) in (Skip, k, update(m,x,v))  
| Seq(s1,s2) -> (s1, Cons(s2,k),m) 
| Ite(b,s1,s2) -> let x=eval_bool(b,m) in 
                (if x then (s1,k,m) else (s2,k,m)) 
| While(b,s1) -> let x=eval_bool(b,m) in 
                if x then (s1,Cons(While(b,s1),k),m)
                     else (Skip,k,m) ;;

let rec run (s,k,m) = match (s,k) with
(Skip, Halt) -> m
| _  -> let (s1,k1,m1) = step(s,k,m) in run(s1,k1,m1) ;;  

let run_prog (p,m) = match p with
Prog(s) ->  run(s,Halt,m) ;;


(** A test program **)

(* x:=1;y:=0;while (x<=5) do (y:=y+x; x:=x+1) *)
  
let s0= Assign("x",Int(1)) ;;
let s1 = Assign("y",Int(0)) ;;
let b = Leq(Id("x"),Int(5)) ;;
let s2  = Assign("y",Add(Id("y"),Id("x"))) ;;
let s3 =  Assign("x",Add(Id("x"),Int(1))) ;;
let s4 = While(b,Seq(s2,s3)) ;; 
let s5 = Seq(s0,Seq(s1,s4)) ;; 
let p = Prog(s5) ;;

let m = [];;

eval_prog(p,m) ;; 

run_prog(p,m);; 




