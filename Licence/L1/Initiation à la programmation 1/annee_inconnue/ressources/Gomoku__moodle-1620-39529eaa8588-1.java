public class Gomoku {

	// Renvoie un plateau vide de taille n.
	public static int[][] emptyBoard(int n) {
		int[][] res = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				res[i][j] = 0;
			}
		}
		return res;
	}

	// Fonction d'affichage du plateau de jeu
	// 0 : case vide
	// 1 : joueur X
	// 2 : joueur O
	public static void printBoard(int[][] board) {
		for (int i = 0; i < board.length; i++) {
			System.out.print((i + 1) + " |");
			for (int j = 0; j < board.length; j++) {
				if (board[i][j] == 0) {
					System.out.print("  ");
				} else if (board[i][j] == 1) {
					System.out.print(" X");
				} else if (board[i][j] == 2) {
					System.out.print(" O");
				}
			}
			System.out.println();
		}
		System.out.print("   ");
		for (int i = 0; i < board.length; i++) {
			System.out.print("——");
		}
		System.out.println();
		System.out.print("    ");
		for (int i = 0; i < board.length; i++) {
			// char numero 65 = 'A'
			System.out.print((char) (65 + i) + " ");
		}
		System.out.println();
	}

	// Renvoie true si il y a cinq 1 à la suite ou cinq 2
	// à la suite dans le tableau donnée en entrée. 
	public static boolean gagneLigne(int[] ligne) {
		int counterX = 0;
		int counterO = 0;
		for (int j = 0; j < ligne.length; j++) {
			if (ligne[j] == 0) {
				counterX = 0;
				counterO = 0;
			} else if (ligne[j] == 1) {
				counterX++;
				counterO = 0;
			} else { // ligne[j] == 2
				counterO++;
				counterX = 0;
			}
			if (counterO >= 5 || counterX >= 5) {
				return true;
			}
		}
		return false;
	}

	// Renvoie la colonne numéro j du plateau board
	public static int[] extraireColonne(int[][] board, int j) {
		int[] colonne = new int[board[j].length];
		for (int i = 0; i < colonne.length; i++) {
			colonne[i] = board[i][j];
		}
		return colonne;
	}

	// Renvoie la diagonale qui commence en (i, j) dans le plateau board
	public static int[] extraireDiagonale (int[][] board, int i, int j) {
		int[] diagonale = new int[Math.min(board.length - i, board.length - j)];
		for (int k = 0; k < diagonale.length; k++) {
			diagonale[k] = board[i+k][j+k];
		}
		return diagonale;
	}

	// Renvoie true si l'un des joueurs a gagné
	public static boolean gagne(int[][] board) {
		for (int i = 0; i < board.length; i++) {
			if (gagneLigne(board[i])) {
				return true;
			}
		}
		for (int j = 0; j < board.length; j++) {
			if (gagneLigne(extraireColonne(board, j))) {
				return true;
			}
		}
		for (int k = 0; k < board.length - 4; k++) {
			if (gagneLigne(extraireDiagonale(board, 0, k))
			    || gagneLigne(extraireDiagonale(board, k, 0))) {
				return true;
			}
		}
		// TODO : reste à vérifier les anti-diagonales
		return false;
	}

	public static void main(String[] args) {
		int[][] board = emptyBoard(8);
		printBoard(board);
		int joueur = 1;
		while (!gagne(board)) {
			System.out.println("Tour du joueur " + joueur);
			String s = System.console().readLine();
			// TODO : vérifier que la chaîne entrée par le joueur est au bon format
			// TODO : vérifier que la case entrée par le joueur ne sort pas du tableau
			// TODO : vérifier que la case entrée par le joueur n'est pas déjà occupée
			int i = s.charAt(1) - '1';
			int j = s.charAt(0) - 'A';
			board[i][j] = joueur;
			printBoard(board);
			joueur = (joueur == 1) ? 2 : 1;
		}
	}
}
