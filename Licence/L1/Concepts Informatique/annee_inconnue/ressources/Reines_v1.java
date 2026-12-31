import java.util.*;

public class Reines_v1 {

    public static int nbSolution = 0;
    
    public static void afficher (boolean[][] echiquier) {
        for (int i = 0; i < echiquier.length; i++) {
            for (int j = 0; j < echiquier.length; j++) {
                if (echiquier[i][j]) {
                    System.out.print("R");
                } else {
                    System.out.print("·");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Fait la liste des colonnes possibles, pour rajouter une reine à la ligne donnée
    public static LinkedList<Integer> choixPossibles(boolean[][] echiquier, int ligne) {
        LinkedList<Integer> choix = new LinkedList<>();
        for (int col = 0; col < 8; col++) {
            boolean menace = false;
            for (int i = 0; i < ligne; i++) {
                for (int j = 0; j < 8; j++) {
                    if (echiquier[i][j]) {
                        if (j == col || Math.abs(i - ligne) == Math.abs(j - col)) {
                            menace = true;
                        }
                    }
                }
            }
            if (!menace) {
                choix.add(col);
            }
        }
        return choix;
    }

    // Résout le problème des 8 reines, on en est à la ligne [ligne].
    public static void enumerer8Reines (boolean[][] echiquier, int ligne) {
        if (ligne == 8) {
            nbSolution++;
            System.out.println("Solution " + nbSolution);
            afficher(echiquier);
        }
        for (int col : choixPossibles(echiquier, ligne)) {
            echiquier[ligne][col] = true;
            enumerer8Reines(echiquier, ligne+1);
            echiquier[ligne][col] = false;
        }
    }

    public static void main(String[] args) {
        boolean[][] echiquier = new boolean[8][8];
        enumerer8Reines(echiquier, 0);
        System.out.println("Total : " + nbSolution);
    }

}
