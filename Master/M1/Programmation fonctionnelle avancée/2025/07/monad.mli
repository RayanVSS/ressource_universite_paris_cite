module type Monad = sig
  type 'a t
  val return : 'a -> 'a t
  val bind : 'a t -> ('a -> 'b t) -> 'b t
  val ( let* ) : 'a t -> ('a -> 'b t) -> 'b t
end

module type MonadZ = sig
  include Monad      
  val zero : 'a t
  val reveal: 'a t -> 'a list (* Handy for the lectures. *)
end

module type MonadZP = sig
  include MonadZ
  val (++) : 'a t-> 'a t -> 'a t
end


module type NonDetB = sig
  include MonadZP

  val reveal : bool t -> bool option
end;;



module type NonDet = sig
  include MonadZP

  val reveal : 'a t -> 'a option
end;;
