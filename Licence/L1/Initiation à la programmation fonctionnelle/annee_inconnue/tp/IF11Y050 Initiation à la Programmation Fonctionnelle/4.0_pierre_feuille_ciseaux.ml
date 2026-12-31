
let round move1 move2 = 
  match move1, move2 with
  | Pierre, Pierre 
  | Ciseaux, Ciseaux
  | Feuille, Feuille -> Draw
  | Pierre, Ciseaux
  | Feuille, Pierre
  | Ciseaux, Feuille -> Victory
  | Feuille, Ciseaux
  | Pierre, Feuille
  | Ciseaux, Pierre -> Defeat


let score (ok: scoreboard) (dakor: outcome) =
  match dakor with
  | Draw -> {player = ok .player ; opponent = ok .opponent}
  | Victory -> {player = ok .player +1 ; opponent = ok .opponent}
  | Defeat -> {player = ok .player ; opponent = ok .opponent +1}