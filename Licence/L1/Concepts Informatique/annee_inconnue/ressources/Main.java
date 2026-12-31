
public class Main {

    /*
     * Objectif : Écrire une fonction "explorer" qui résout le labyrinthe.
     * 
     * Il n'y a pas besoin de modifier les fichiers Labyrinthe.java et Case.java.
     * 
     * On pourra utiliser :
     * 
     * - La méthode voisin(char dir) de la classe Case, qui renvoie la case voisine
     * dans la direction donnée ('H', 'B', 'G', 'D'). Attention, cette méthode ne
     * vérifie pas si la case voisine est une case valide.
     * 
     * - La méthode deplacer(char dir) de la classe Labyrinthe, qui déplace la
     * position courante dans la direction indiquée ('H', 'B', 'G', 'D').
     * Si la position est invalide, cela déclenche une erreur.
     * 
     * - Les méthodes poserUnCaillou() et enleverUnCaillou() de la classe
     * Labyrinthe, qui permettent de marquer la position courante comme
     * déjà visitée.
     * 
     * - Les attributs de la classe Labyrinthe :
     * - laby.grille : matrice qui représente le labyrinthe.
     * - laby.tailleX et laby.tailleY : taille du labyrinthe.
     * - laby.entree et laby.sortie : cases d'entrée et de sortie.
     * - laby.position : case courante.
     * 
     * Les valeurs dans la grille du labyrinthe sont :
     * - 0 pour un couloir
     * - 1 pour un mur
     * - 2 pour l'entrée
     * - 3 pour la sortie
     * - 4 pour un caillou (case déjà visitée)
     * On peut aussi utiliser les constantes Labyrinthe.COULOIR, etc.
     */

    public static Labyrinthe laby;

    public static void main(String[] args) {
        laby = new Labyrinthe("labyrinthe1.txt");
        laby.deplacer('D');
        laby.deplacer('D');
        laby.deplacer('D');
        laby.deplacer('B');
        laby.deplacer('B');
        laby.deplacer('G');
        laby.deplacer('G');
    }
}
