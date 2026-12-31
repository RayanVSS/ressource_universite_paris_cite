public class Gomoku {

    public static void main(String[] args) {
        int[][] board = new int[10][10];
        // convention : 0 = libre, 1 = joueur A, 2 = joueur B
        board[4][2] = 1;
        board[5][3] = 1;
        board[5][4] = 1;
        board[5][5] = 1;
        board[5][6] = 1;
        board[6][4] = 1;
        board[4][6] = 1;
        board[3][7] = 1;
        board[2][8] = 1;
        
        board[0][2] = 2;
        board[4][4] = 2;
        board[4][2] = 2;
        board[5][2] = 2;
        board[6][2] = 2;
        board[7][2] = 2;
        affiche(board);
        message(board);
    }

    public static void affiche(int[][] t) {
        String s = "";
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                s = "_";
                if (t[i][j] == 1) {
                    s = "A";
                }
                if (t[i][j] == 2) {
                    s = "B";
                }
                System.out.print(s + " ");
            }
            System.out.println();
        }
    }

    public static void message (int[][] t) {
        boolean a = gagne(t, 1);
        boolean b = gagne(t, 2);
        if (a) {
            System.out.println("Joueur A a gagné.");
        }
        if (b) {
            System.out.println("Joueur B a gagné.");
        }
        if (!a && !b) {
            System.out.println("Aucun gagnant pour l'instant.");
        }
    }

    public static boolean gagne(int[][] t, int jouer) {
        // tester chaque ligne
        for (int i = 0; i < t.length; i++) {
            if (cinq(t[i], jouer)) {
                return true;
            }
        }
        // tester chaque colonne
        for (int j = 0; j < t.length; j++) {
            if (cinq(colonneEnLigne(t, j), jouer)) {
                return true;
            }
        }
        // tester chaque diag
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t.length; j++) {
                if (cinq(diag1EnLigne(t, i, j), jouer) || cinq(diag2EnLigne(t, i, j), jouer)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean cinq(int[] t, int joueur) {
        int max = 0; // stocker le max longeuer d'une serie
        int c = 0; // pour compter le serie actu de jouer
        for (int i = 0; i < t.length; i++) {
            if (t[i] != joueur) { // ce n'est pas a jouer
                if (c > max) { // MAJ de max
                    max = c;
                }
                c = 0; // fin d'un serie, reset c
            } else { // c'est a joueur, on doit compter
                c++;
            }
        }
        if (c > max) { // MAJ de max après la boucle
            max = c;
        }
        if (max >= 5) { // tester si jouer a gagné
            return true;
        }
        return false;
    }

    public static int[] colonneEnLigne(int t[][], int j) {
        int[] res = new int[t.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = t[i][j];
        }
        return res;
    }

    // de haut en bas et de gauche à droite
    public static int[] diag1EnLigne(int t[][], int i, int j) {
        // combien d'éléments stocker ?
        // minimum entre <t.length - i> et <t.length - j>
        int n = (t.length - i < t.length - j) ? t.length - i : t.length - j;
        int[] res = new int[n];
        for (int k = 0; k < res.length; k++) {
            res[k] = t[i + k][j + k];
        }
        return res;
    }

    // de haut en bas et de droite à gauche
    public static int[] diag2EnLigne(int t[][], int i, int j) {
        // combien d'éléments stocker ?
        // minimum entre <i + 1> et <t.length - j>
        int n = (i + 1 < t.length - j) ? i + 1 : t.length - j;
        int[] res = new int[n];
        for (int k = 0; k < res.length; k++) {
            res[k] = t[i - k][j + k];
        }
        return res;
    }

}
