import static poly.Polynom.*;

import java.util.List;
import poly.Polynom;

class PolyDemo {

  public static void main(String[] args) {
    // un polynôme constant:
    Polynom c1 = constant(1);
    // le monôme unitaire de degré 1:
    Polynom x = X;
    // la somme de deux polynômes
    Polynom xPlus1 = plus(x, c1);
    // le produit de deux polynômes;
    Polynom xPlus1Carre = times(xPlus1, xPlus1);
    List<Integer> xPlus1CarreDevelope = xPlus1Carre.develop();

    // affichage et évaluation
    evalueEtAffiche(c1, 0);
    evalueEtAffiche(x, 12);
    evalueEtAffiche(xPlus1, -3);
    evalueEtAffiche(xPlus1Carre, -5);

    // développement
    System.out.printf(
      "Le développement de %s est %s.\n",
      xPlus1Carre,
      xPlus1CarreDevelope
    );

    // dérivées
    Polynom derivee = xPlus1Carre.diff();
    System.out.printf(
      "La dérivée de %s est %s.\nSon développement est %s.\n",
      xPlus1Carre,
      derivee,
      derivee.develop()
    );
  }

  private static void evalueEtAffiche(Polynom p, int x) {
    System.out.printf("Pour X = %s, on a %s = %s\n", x, p, p.value(x));
  }
}
