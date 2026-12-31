import static firstorder.FirstOrder.*;

import firstorder.FirstOrder;
import java.util.Map;
import java.util.Set;

class FirstOrderDemo {

  public static void main(String[] args) {
    FirstOrder.Formula tt = TRUE; // true
    FirstOrder.Formula ff = FALSE; // false
    FirstOrder.Formula xEstPair = atom("estPair", "x"); // estPair(x)
    FirstOrder.Formula xEstPetit = atom("estPetit", "x"); // estPetit(x)
    FirstOrder.Formula xPetitEtPair = and(xEstPetit, xEstPair);
    FirstOrder.Formula psi = or(xEstPair, ff);
    // mais aussi, notation infixe :
    FirstOrder.Formula psi2 = xEstPair.or(tt).and(ff); // (xEstPair OU tt) ET ff
    FirstOrder.Formula psi3 = xEstPetit.and(ff).or(tt); // (xEstPetit ET ff) OU tt
    FirstOrder.Formula psi4 = not(xEstPetit); // x est grand
    FirstOrder.Formula psi5 = forAll("x", xEstPair); // tous les entiers sont pairs
    FirstOrder.Formula existePetitEntierPair = exists("x", xPetitEtPair);

    // évaluation
    // d'abord on fixe le domaine et les prédicats
    FirstOrder.Interpretation interpr = interpretation(
      // domaine
      Set.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9),
      // prédicats
      Map.of("estPair", Set.of(0, 2, 4, 6, 8), "estPetit", Set.of(0, 1, 2, 3))
    );
    // puis on évalue des formules... à condition qu'elles soient closes
    if (existePetitEntierPair.freeVariables().isEmpty()) {
      boolean result = interpr.eval(existePetitEntierPair);
      System.out.println("Existence petit entier pair :" + result);
    } else {
      System.out.println("La formule comporte des variables libres!");
    }

    // on sait déjà que x est libre dans xEstPair. Affectons lui la valeur 0 avant d'évaluer cette formule :
    boolean result2 = interpr.eval(Map.of("x", 0), xEstPair);
    System.out.println("Zéro est pair :" + result2);
  }
}
