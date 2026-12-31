import java.util.*;


public class carreLatin {

    static int dim = 4; //dimension du carré latin

    static int[][] grille = new int[dim][dim]; // la grille du carré latin


    
    static void initializeGrille(){ 
		// initialiser la grille en remplissant la première ligne et 
		// la première colonne pour obtenir un carré latin normalisé
        for (int i = 0; i < dim; i++) {
            grille[0][i] = i+1;
            grille[i][0] = i+1;
        }
    }

    // 0 dans la grille représente une case vide



    // On remplit la grille dans l'ordre suivant 1,2,3..

    // chaque position a deux coordonnées et on commence à remplir à partir de (1,1)

    /*

    la première ligne et la première colonne sont déjà remplies par # par exmp.

    # # # #
    # 1 2 3
    # 4 5 6
    # 7 8 9

    */

    // 'pos' est  la prochaine position à remplir dans la grille qui est un tableau de taille 2; 
    // pos[0], pos[1] sont les coordonnées


    static int[] nextPos(int[] pos) { 
		// cette fonction donne la prochaine position après pos. 
		// Si elle dépasse de la grille, elle renvoie  la position (dim,1)
        
        int[] next = new int[] {pos[0], pos[1]+1}; // colonne suivante

        if (next[1] >= dim) // si pos est dans la dernière colonne, passer à la ligne suivante, avec l'indice de colonne 1
            next = new int[] {pos[0]+1, 1};

        return next;
    }


    static boolean isSolutionComplete(int[] pos){ // vérifier si la grille est remplie
        return pos[0] >= dim; // si la position suivante a dépassé la grille
    }



    static boolean isValid(int[] pos, int n) { // Ici, on suppose que la grille est une solution partielle 
        // et on vérifie si l'ajout de n en position pos est toujours une solution partielle.
        for (int i = 0; i < dim; i++) {
            if (grille[pos[0]][i] == n || grille[i][pos[1]] == n)
                return false;
        }

        return true;
    }

    

    static void printGrille() { // afficher la grille
        for(int i = 0; i < dim; i++) {
            for(int j = 0; j < dim; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }
    }

    static ArrayList<Integer> possibles(int[] pos) { // renvoie la liste de tous les n valides qui peuvent être ajoutés à la position pos
        ArrayList<Integer> numbers = new ArrayList<Integer>();

        for (int i = 1; i <= dim; i++) {
            if (isValid(pos, i))
                numbers.add(i);
        }

        return numbers;
    }

    static void backtrackCarre(int[] pos) { // Cette fonction affiche tous les carrés latins normalisés, 
        //qui peuvent être construits à partir d'une solution partielle en commençant le remplissage à partir de la position pos
        if (isSolutionComplete(pos)) {
            printGrille();
            System.out.print("\n\n");
        }
        else {
            for (int j : possibles(pos)) {
                grille[pos[0]][pos[1]] = j; // mettre le choix j en position pos
                backtrackCarre(nextPos(pos)); // appeler backtrack récursivement
                grille[pos[0]][pos[1]] = 0; //remonter dans l'arbre des solutions partielles
            }
        }
    }

    public static void main(String[] args) {
        initializeGrille(); // initialise grille
        backtrackCarre(new int[] {1, 1}); // commencer remplissage à la position (1,1)
    }
}



/*
import java.util.*;


public class carreLatin {

    static int dim = 4; 

    static int[][] grille = new int[dim][dim]; 


    
    static void initializeGrille(){ 
        for (int i = 0; i < dim; i++) {
            grille[0][i] = i+1;
            grille[i][0] = i+1;
        }
    }


    static int[] nextPos(int[] pos) { 

        
        int[] next = new int[] {pos[0], pos[1]+1}; 

        if (next[1] >= dim) 
            next = new int[] {pos[0]+1, 1};

        return next;
    }


    static boolean isSolutionComplete(int[] pos){
        return pos[0] >= dim; 
    }



    static boolean isValid(int[] pos, int n) { 
        for (int i = 0; i < dim; i++) {
            if (grille[pos[0]][i] == n || grille[i][pos[1]] == n)
                return false;
        }

        return true;
    }

    

    static void printGrille() {
        for(int i = 0; i < dim; i++) {
            for(int j = 0; j < dim; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }
    }

    static ArrayList<Integer> possibles(int[] pos) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        for (int i = 1; i <= dim; i++) {
            if (isValid(pos, i))
                numbers.add(i);
        }

        return numbers;
    }

    static void backtrackCarre(int[] pos) { 
        if (isSolutionComplete(pos)) {
            printGrille();
            System.out.print("\n\n");
        }
        else {
            for (int j : possibles(pos)) {
                grille[pos[0]][pos[1]] = j;
                backtrackCarre(nextPos(pos));
                grille[pos[0]][pos[1]] = 0;
            }
        }
    }

    public static void main(String[] args) {
        initializeGrille();
        backtrackCarre(new int[] {1, 1});
    }
}
*/