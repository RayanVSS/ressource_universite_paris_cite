import java.util.*;

class Coup {
    int x;
    int y;

    public Coup(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toString() {
        String res = "";
        res += (char) (this.y + 'A');
        res += (char) (this.x + '1');
        return res;
    }
}

class Resultat {
    int score;
    Coup coup;

    public Resultat(int s, Coup c) {
        this.score = s;
        this.coup = c;
    }
}

public class TicTacToe {

    // Fonction d'affichage du plateau de jeu
    // 0 : case vide
    // 1 : joueur X
    // 2 : joueur O
    public static void afficherGrille(int[][] grille) {
        System.out.println("  ┌───┬───┬───┐");
        for (int i = 2; i >= 0; i--) {
            System.out.print((i + 1) + " │");
            for (int j = 0; j < grille.length; j++) {
                if (grille[i][j] == 0) {
                    System.out.print("   │");
                } else if (grille[i][j] == 1) {
                    System.out.print(" 🞬 │");
                } else if (grille[i][j] == 2) {
                    System.out.print(" 🞅 │");
                }
            }
            System.out.println();
            if (i > 0) {
                System.out.println("  ├───┼───┼───┤");
            } else {
                System.out.println("  └───┴───┴───┘");
            }
        }
        System.out.print("    ");
        for (int i = 0; i < grille.length; i++) {
            System.out.print((char) ('A' + i) + "   ");
        }
        System.out.println("\n");
    }

    // Valeur renvoyée :
    // -1 : joueur 2 gagne
    // 0 : match nul
    // 1 : joueur 1 gagne
    // null : la partie n'est pas terminée
    public static Integer gagnant(int[][] grille) {
        // Vérification des lignes
        for (int i = 0; i < 3; i++) {
            if (grille[i][0] == grille[i][1] && grille[i][1] == grille[i][2]) {
                if (grille[i][0] == 1)
                    return 1;
                if (grille[i][0] == 2)
                    return -1;
            }
        }
        // Vérification des colonnes
        for (int i = 0; i < 3; i++) {
            if (grille[0][i] == grille[1][i] && grille[1][i] == grille[2][i]) {
                if (grille[0][i] == 1)
                    return 1;
                if (grille[0][i] == 2)
                    return -1;
            }
        }
        // Vérification des diagonales
        if (grille[0][0] == grille[1][1] && grille[1][1] == grille[2][2]
                || grille[0][2] == grille[1][1] && grille[1][1] == grille[2][0]) {
            if (grille[1][1] == 1)
                return 1;
            if (grille[1][1] == 2)
                return -1;
        }
        // Est-ce qu'il reste des cases vides ?
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j] == 0)
                    return null;
            }
        }
        return 0; // Match nul
    }

    // Vérifie si les coordonnées saisies par l'utilisateur sont valides
    public static boolean entreeValide(int i, int j, int[][] grille) {
        if (i < 0 || i > 2 || j < 0 || j > 2) {
            System.out.print("Coordonnées invalides. Veuillez entrer une case valide : ");
            return false;
        }
        if (grille[i][j] != 0) {
            System.out.print("Case déjà occupée. Veuillez entrer une case valide : ");
            return false;
        }
        return true;
    }

    // Demande à l'utilisateur de rentrer les coordonnées d'un coup.
    public static Coup coupUtilisateur(int[][] grille) {
        int x = -1;
        int y = -1;
        do {
            String s = System.console().readLine();
            y = s.charAt(0) - 'A';
            x = s.charAt(1) - '1';
        } while (!entreeValide(x, y, grille));
        return new Coup(x, y);
    }

    // Gère le tour d'un joueur donné.
    // Le joueur 1 est l'utilisateur, le joueur 2 est l'ordinateur.
    public static void tour(int[][] grille, int joueur) {
        afficherGrille(grille);
        System.out.print("Tour du joueur " + joueur + " : ");
        if (joueur == 1) {
            Coup c = coupUtilisateur(grille);
            grille[c.x][c.y] = joueur;
        }
        if (joueur == 2) {
            Coup c = resoudre(grille, joueur).coup;
            System.out.println(c);
            grille[c.x][c.y] = joueur;
        }
    }

    // Joue une partie contre l'ordinateur.
    public static void jouerUnePartie() {
        int[][] grille = new int[3][3];
        int joueur = 1;
        Integer gagnant = null;
        do {
            tour(grille, joueur);
            joueur = (joueur == 1) ? 2 : 1;
            gagnant = gagnant(grille);
        } while (gagnant == null);
        afficherGrille(grille);
        switch (gagnant) {
            case 1:
                System.out.println("Le joueur 1 a gagné !");
                break;
            case -1:
                System.out.println("Le joueur 2 a gagné !");
                break;
            case 0:
                System.out.println("Match nul !");
                break;
        }
    }

    // Renvoie la liste des coups possibles pour une grille donnée
    public static List<Coup> coupsPossibles(int[][] grille) {
        List<Coup> possibles = new LinkedList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j] == 0) {
                    possibles.add(new Coup(i, j));
                }
            }
        }
        return possibles;
    }

    // Renvoie le meilleur résultat possible du point de vue du joueur donné.
    //   -1 : joueur 2 gagne
    //    0 : match nul
    //    1 : joueur 1 gagne
    // Donc le joueur 1 cherche à maximiser, le joueur 2 cherche à minimiser.
    public static Resultat resoudre(int[][] grille, int joueur) {
        Integer gagnant = gagnant(grille);
        if (gagnant != null) {
            return new Resultat(gagnant, null);
        }
        int valeur = (joueur == 1) ? -1 : 1;
        Coup meilleurCoup = null;
        for (Coup c : coupsPossibles(grille)) {
            grille[c.x][c.y] = joueur;
            int autreJoueur = (joueur == 1) ? 2 : 1;
            Resultat res = resoudre(grille, autreJoueur);
            grille[c.x][c.y] = 0;
            if (joueur == 1 && res.score >= valeur) {
                valeur = res.score;
                meilleurCoup = c;
            }
            if (joueur == 2 && res.score <= valeur) {
                valeur = res.score;
                meilleurCoup = c;
            }
        }
        return new Resultat(valeur, meilleurCoup);
    }

    public static void main(String[] args) {
        jouerUnePartie();
    }
}
