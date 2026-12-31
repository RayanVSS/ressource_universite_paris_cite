module Tree = struct
  type tree = Leaf | Node of int * tree * tree

  type t = tree

  let rec equal t1 t2 = match (t1, t2) with
    | Leaf, Leaf -> true
    | Node(x, lt1, rt1), Node (y, lt2, rt2) -> 
        x==y && equal lt1 rt1 && equal rt1 rt2
    | _ -> false

  let hash tree = Hashtbl.hash tree

  let rec size t = match t with
    | Leaf -> 0
    | Node(x, lt, rt) -> 1 + size lt + size rt

  let compare t1 t2 = size t1 - size t2 
end


module type HASHABLE_TREE = sig
  type t
  val equal : t -> t -> bool
  val hash : t -> int
end
module Hashable_Tree = (Tree : HASHABLE_TREE)

module HTree = Hashtbl.Make (Hashable_Tree)



module type ORDERED_TREE = sig
  type t
  val compare : t -> t -> int
end

module Ordered_Tree = (Tree : ORDERED_TREE) 



module TreeSet = 
struct
  include Set.Make (Ordered_Tree)
  let hash set = Hashtbl.hash set
end


module HTreeSet = Hashtbl.Make  (TreeSet) 
