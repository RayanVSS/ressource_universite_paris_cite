import java.util.*;

class Case {
    int x;
    int y;

    public Case(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toString () {
        return "(" + this.x + ", " + this.y + ")";
    }
}

public class Exercice3_Solution2 {

    // Attention : on vérifie juste si la case est dans la grille
    public static boolean caseValide(char[][] grille, Case c) {
        return (c.x >= 0 && c.x < grille.length
                && c.y >= 0 && c.y < grille[c.x].length);
    }

    // Remplace la fonction choixPossibles : on renvoie la liste des cases
    // voisines, sans vérifier si contiennent un caractère particulier.
    public static LinkedList<Case> voisines(char[][] grille, Case c) {
        LinkedList<Case> liste = new LinkedList<>();
        int[] tabX = { 1, 1, -1, -1, 0, 0, 1, -1 };
        int[] tabY = { 1, -1, 1, -1, 1, -1, 0, 0 };
        for (int i = 0; i < 8; i++) {
            Case voisin = new Case(c.x + tabX[i], c.y + tabY[i]);
            if (caseValide(grille, voisin)) {
                liste.add(voisin);
            }
        }
        return liste;
    }

    // Explication des arguments :
    // - grille : la grille de lettres
    // - mot : le mot à chercher
    // - i : l'indice courant dans le mot, on commence avec i = 0
    // - c : la case courante
    // - visite : indique les cases déjà visitées
    public static boolean cheminDepuisCase(char[][] grille, String mot, int i, Case c, boolean[][] visite) {
        if (i == mot.length()) {
            return true;
        }
        if (grille[c.x][c.y] != mot.charAt(i)) {
            return false;
        }
        if (visite[c.x][c.y]) {
            return false;
        }
        visite[c.x][c.y] = true; // On marque que la case c est visitée
        for (Case v : voisines(grille, c)) {
            if (cheminDepuisCase(grille, mot, i + 1, v, visite)) {
                return true;
            }
        }
        visite[c.x][c.y] = false; // On backtrack
        return false;
    }

    // Pour le bonus qui renvoie le chemin, il faut ajoute un argument
    // supplémentaire : le chemin en cours de construction
    public static LinkedList<Case> cheminDepuisCaseBonus(char[][] grille, String mot, int i, Case c, boolean[][] visite, LinkedList<Case> chemin) {
        if (i == mot.length()) {
            return chemin;
        }
        if (visite[c.x][c.y] || mot.charAt(i) != grille[c.x][c.y]) {
            return null;
        }
        visite[c.x][c.y] = true;
        chemin.add(c);
        for (Case v : voisines(grille, c)) {
            LinkedList<Case> res = cheminDepuisCaseBonus(grille, mot, i + 1, v, visite, chemin);
            if (res != null) {
                return res;
            }
        }
        chemin.removeLast();
        visite[c.x][c.y] = false;
        return null;
    }

    public static void resoudre(char[][] grille, String mot) {
        boolean[][] visite = new boolean[grille.length][grille[0].length];
        LinkedList<Case> chemin = new LinkedList<>();
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                LinkedList<Case> res = cheminDepuisCaseBonus(grille, mot, 0, new Case(i, j), visite, chemin);
                if (res != null) {
                    System.out.println("Trouvé depuis la case : " + i + " " + j);
                    System.out.println("Chemin : " + res);
                    return;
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