import java.util.Arrays;
import java.util.Random;

public class TestsSection9 {

    public static Random gen = new Random();

    public static int randRange(int a, int b) {
        return gen.nextInt(a, b + 1);
    }

    /****************
     * Exercice 152 *
     ****************/
    public static boolean isInMatrix(int[][] m, int n) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j] == n) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void testInMatrix() {
        System.out.println("-----Début des tests isInMatrix-----");
        int[][] m1 = { { 0, 1, 2 }, { 3, 4, 5 } };
        boolean bug = false;
        for (int n = 0; n <= 10; n++) {
            boolean res = isInMatrix(m1, n);
            if (res != (0 <= n && n <= 5)) {
                bug = true;
                System.out.println("Le test numéro " + n + " a échoué");
            }
        }
        if (!bug) {
            System.out.println("Tous les tests sont ok.");
        }
        System.out.println("-----Fin des tests isInMatrix-----\n");
    }

    /****************
     * Exercice 153 *
     ****************/
    public static void testOneInput(int[] tab, int attendu) {
        int res = maxTableau(tab);
        if (res == attendu) {
            System.out.printf("Test OK pour tab = %s\n", Arrays.toString(tab));
        } else {
            System.out.printf("Erreur pour tab = %s, attendu : %d, résultat : %d\n", Arrays.toString(tab), attendu, res);
        }
    }

    public static int[] randomArray(int n, int min, int max) {
        int[] t = new int[n];
        for (int i = 0; i < n; i++) {
            t[i] = randRange(min, max);
        }
        return t;
    }

    public static boolean elementOf(int[] tab, int x) {
        for (int y : tab) {
            if (x == y) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMaximum(int[] tab, int x) {
        for (int y : tab) {
            if (x < y) {
                return false;
            }
        }
        return true;
    }

    public static void randomTests() {
        System.out.println("-----Début des tests maxTableau-----");
        boolean bug = false;
        for (int n = 0; n < 1000; n++) {
            int[] tab = randomArray(10, -500, 500);
            int res = maxTableau(tab);
            if (!(elementOf(tab, res) && isMaximum(tab, res))) {
                bug = true;
                System.out.printf("Erreur pour tab = %s, résultat : %d\n", Arrays.toString(tab), res);
            }
        }
        if (!bug) {
            System.out.println("Tous les tests randomisés sont OK");
        }
        System.out.println("-----Fin des tests maxTableau-----\n");
    }

    public static void main(String[] args) {
        testInMatrix();
        randomTests();
    }





































    // Fonction à tester et débugguer

    /*
     * Calcule l’élément maximal d’un tableau d’entiers
     * Entrée : un tableau d'entiers tab
     * Sortie : un entier x, tel que
     * (1) x est un élément du tableau tab
     * (2) x est supérieur ou égal à tous les éléments du tableau tab
     */
    public static int maxTableau(int[] tab) {
        int max = 0;
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
        }
        return max;
    }

}