import java.util.*;


/*
Un domino possède quatre chiffres sur ses quatre faces. 
Le but est de remplir une grille de dimension dim avec des dominos, 
de sorte que les nombres sur les côtés adjacents de deux dominos face à face soient les mêmes.
*/

public class Wang{
	
	// Chaque domino est un tableau mais les dominos sont numérotés 1,2,3..
	//0 dans la grille représente une case vide


	static int[][] dom0 = {{0,0,0,2},{0,2,1,2},{1,2,0,0}} ; // L'ensemble des domnios numérotés 1,2,3...

	static int dim = 4; // Dimension de la grille où seront placés les domnios
	static int [][] grille = new int[dim][dim]; 
	// La grille de dimension dim. Dans la grille, on va placer les numéros des dominos. 

	static int[] getDomino(int dominoNumber){ // Obtenir un domnio à partir de son numéro
		return(dom0[dominoNumber-1]);
	}


	static int ouestDeDomino(int[] domino){ // Chiffre à l'ouest de domino
		return(domino[0]);
	}

	static int estDeDomino(int[] domino){ // Chiffre à l'est du domino
		return(domino[2]);
	}

	static int nordDeDomino(int[] domino){ // Chiffre au nord de domino
		return(domino[1]);
	}

	static int sudDeDomino(int[] domino){ // Chiffre au sud de domino
		return(domino[3]); 
	}

	static void printGrille() { // afficher la grille
        for(int i = 0; i < dim; i++) {
            for(int j = 0; j < dim; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }
    }

  // On remplit la grille dans l'ordre suivant 1,2,3..

    // chaque position a deux coordonnées et on commence à remplir à partir de (0,0)

    /*



     1  2  3  4
     5  6  7  8
     9 10 11 12

    */

    // 'pos' est  la prochaine position à remplir dans la grille qui est un tableau de taille 2; 
    // pos[0], pos[1] sont les coordonnées

	static int[] nextPos(int[] pos) { 
		// cette fonction donne la prochaine position après pos. Si elle dépasse de la grille, elle renvoie  la position (dim,0)
        
        int[] next = new int[] {pos[0], pos[1]+1};

        if (next[1] >= dim)
            next = new int[] {pos[0]+1, 0};

        return next;
    }


	static boolean isCompleteSolution(int[] pos){ // vérifier si la grille est remplie avec les dominos
		return(pos[0]==dim);
	}

	//Puisque l'on remplit les dominos dans l'ordre indiqué, et que l'on suppose qu'une solution partielle est légale
	//Il suffit de vérifier si un domino est compatible avec le domino voisin du dessus et le domino voisin de gauche.
	

	static boolean isCompatibleNeighbourUp(int[] pos, int dominoNumber){
		// vérifier si le domino est compatible avec le voisin du dessus
		
		if(pos[0]>0){// vérifier s'il y a un domino au-dessus
			int[] dominoAtPos = getDomino(dominoNumber);
			int[] dominoAbove = getDomino(grille[pos[0]-1][pos[1]]);

			return(nordDeDomino(dominoAtPos) == sudDeDomino(dominoAbove));
		}
		return true;
	}

	static boolean isCompatibleNeighbourLeft(int[] pos, int dominoNumber){
		// Vérifier si le domino est compatible avec le voisin de gauche

		if(pos[1]>0){// vérifier s'il y a un domino voisin à gauche
			int[] dominoAtPos = getDomino(dominoNumber);
			int[] dominoLeft = getDomino(grille[pos[0]][pos[1]-1]);

			return(ouestDeDomino(dominoAtPos) == estDeDomino(dominoLeft));
		}
		return true;
	}


	static boolean isLegalDomino(int[] pos,int dominoNumber){ 
		// vérifier si le domino peut être légalement placé en position pos

		return(isCompatibleNeighbourLeft(pos,dominoNumber) && isCompatibleNeighbourUp(pos,dominoNumber));
	}

	static ArrayList<Integer> possible(int[] pos){
		// renvoie la liste de tous les dominos valides qui peuvent être placés à la position pos

		ArrayList<Integer> ArrayDomino = new ArrayList<Integer>();
		for(int dominoNumber =1; dominoNumber < dom0.length +1;dominoNumber++){
			if(isLegalDomino(pos,dominoNumber)) ArrayDomino.add(dominoNumber);
		}
		return ArrayDomino;
	}



	static void backtrackWang(int[] pos){ // Cette fonction affiche tous les pavages
        //qui peuvent être construits à partir d'une solution partielle en commençant par placer un domino à la position pos

		if(isCompleteSolution(pos)){
			printGrille();
			System.out.println("\n\n");
		}
		else{
			for(int dominoNumber : possible(pos)){
				grille[pos[0]][pos[1]] = dominoNumber;  // mettre domino en position pos
				backtrackWang(nextPos(pos)); // // appeler backtrack récursivement
				grille[pos[0]][pos[1]] = 0;  //remonter dans l'arbre des solutions partielles
			}
		}
	}

	public static void main(String[] args) {
		backtrackWang(new int[]{0,0}); // commencer remplissage à la position (0,0)
	}
}