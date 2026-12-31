import java.util.*;

public class CarreLatin {

    public static int[][] sol;

    // Initialise le tableau solution
    public static void initialize(int n) {
	sol = new int[n][n];
	for (int i = 0; i < n; i++) {
	    for (int j = 0; j < n; j++) {
		if (i == 0) sol[i][j] = j+1;      // Première ligne : 1, 2, 3, ...
		else if (j == 0) sol[i][j] = i+1; // Première colonne : 1, 2, 3, ...
		else sol[i][j] = 0;               // Le reste : 0 représente une case vide
	    }
	}
    }

    // Affiche une solution
    public static void printSolution(int n) {
	for (int i = 0; i < n; i++) {
	    for (int j = 0; j < n; j++) {
		System.out.print("| " + sol[i][j] + " ");
	    }
	    System.out.println("|");
	}
	System.out.println();
    }

    // Représente les coordonnées d'une case du tableau solution
    public static class Point {
	int x;
	int y;

	public Point(int x, int y) {
	    this.x = x;
	    this.y = y;
	}
    }

    // Renvoie la prochaine case vide du tableau solution
    public static Point nextCell(int n) {
	for (int i = 1; i < n; i++) {
	    for (int j = 1; j < n; j++) {
		if (sol[i][j] == 0) return new Point(i, j);
	    }
	}
	return null; // Si toutes les cases sont remplies, on renvoie null
    }

    // Renvoie la liste des valeurs possible pour la case aux coordonnées (p.x, p.y).
    // On suppose qu'on a déjà rempli toutes les cases à gauche et au-dessus.
    public static LinkedList<Integer> possibles(int n, Point p) {
	LinkedList<Integer> res = new LinkedList<Integer>();
	for (int k = 1; k <= n; k++) {
	    boolean ok = true;

	    // On teste la ligne p.x
	    for (int j = 0; j < p.y; j++) {
		if (sol[p.x][j] == k) {
		    ok = false;
		}
	    }

	    // On teste la colonne p.y
	    for (int i = 0; i < p.x; i++) {
		if (sol[i][p.y] == k) {
		    ok = false;
		}
	    }
	    
	    if (ok) {
		res.add(k);
	    }
	}
	return res;
    }

    // Affiche tous les carrés latins de taille n
    public static void generate (int n) {
	Point p = nextCell(n);  
	if (p == null) {        // nextCell(n) == null :
	    printSolution(n);   // plus de case vide, la solution est complète.
	}
	else {
	    for (int k : possibles(n, p)) {
		sol[p.x][p.y] = k;
		generate(n);
		sol[p.x][p.y] = 0;
	    }
	}
    }

    // Utilisation : java CarreLatin 4
    public static void main (String[] args) {
	int n = Integer.valueOf(args[0]);
	initialize(n);
	generate(n);
    }

}
