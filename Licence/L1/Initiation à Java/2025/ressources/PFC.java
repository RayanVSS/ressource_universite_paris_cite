import java.util.Random;

public class PFC {

    static Random rand = new Random();

    public static int randRange(int a, int b) {
        return (rand.nextInt(b - a) + a);
    }

    public static String tirage() {
        // compléter ici la fonction pour l'exercice 1.1
        return "à compléter";
    }

    public static void main(String[] args) {
        // N'oublier pas de tester ici les fonctions définies préalablement.
        // Par exemple, nous testons ci-dessous la fonction tirage
        for (int i = 0; i < 10; i++) {
            System.out.println(tirage());
        }
    }
}
