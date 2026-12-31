import java.util.*;

class Case {
    int x;
    int y;

    public Case(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class Exercice3_Solution1 {

    public static boolean caseValide(char[][] grille, Case c, char x) {
        if (c.x < 0 || c.x >= grille.length || c.y < 0 || c.y >= grille[c.x].length) {
            return false;
        }
        return (grille[c.x][c.y] == x);
    }

    public static LinkedList<Case> choixPossibles(char[][] grille, Case c, char x) {
        LinkedList<Case> choix = new LinkedList<>();
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (!(i == 0 && j == 0)) {  // Pour éviter de rester sur place
                    Case voisin = new Case(c.x + i, c.y + j);
                    if (caseValide(grille, voisin, x)) {
                        choix.add(voisin);
                    }
                }
            }
        }
        return choix;
    }

    // Attention : pour s'éviter des vérifications en double,
    //   on suppose ici que l'on appelle toujours la fonction
    //   sur une case c telle que grille[c.x][c.y] == mot.charAt(0)
    // Il faudra respecter ça dans la fonction resoudre
    public static boolean cheminDepuisCase(char[][] grille, String mot, Case c) {
        if (mot.length() <= 1) {
            return true;
        }
        for (Case voisine : choixPossibles(grille, c, mot.charAt(1))) {
            grille[c.x][c.y] = '\0'; // Marquage des cases visitées
            if (cheminDepuisCase(grille, mot.substring(1), voisine)) {
                return true;
            }
            grille[c.x][c.y] = mot.charAt(0); // On backtrack
        }
        return false;
    }

    public static void resoudre(char[][] grille, String mot) {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                if (grille[i][j] == mot.charAt(0)) {
                    if (cheminDepuisCase(grille, mot, new Case(i, j))) {
                        System.out.println("Trouvé depuis la case : " + i + " " + j);
                        return; // On s'arrête dès le premier chemin trouvé
                    }
                }
            }
        }
        System.out.println("Aucun chemin trouvé");
    }

    public static void main(String[] args) {
        char[][] grille = {
                { 'T', 'K', 'B', 'C', 'I' },
                { 'U', 'A', 'I', 'V', 'V' },
                { 'S', 'C', 'R', 'S', 'I' },
                { 'C', 'E', 'U', 'T', 'S' },
                { 'E', 'R', 'E', 'C', 'P' },
        };
        resoudre(grille, "RECURSIVITE");
    }
}
