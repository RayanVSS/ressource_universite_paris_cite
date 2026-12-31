/**
 * Vous pouvez visualiser l'exécution de ce programme sur le site 
 * http://pythontutor.com/java.html#mode=edit
 * Le code est trop long si vous le copiez en entier tel quel,
 * mais il suffit par exemple de supprimer les commentaires.
 */
public class TestTableaux {
    /** Fonction pour arricher les valeurs du tableau à 2 dimensions tab
     * @param tab
     */
    public static  void afficher(int[][] tab) {
	for(int i = 0; i < tab.length; i++) {
	    for(int j = 0; j < tab[i].length; j++) {
		System.out.print(tab[i][j] + " ");
	    }
	    System.out.println();
	}
    }
    
    public static void main(String[] args) {
	/** Un petit rappel :
         *  déclaration et initialisation d'un tableau unidimensionnel
	 */
	int[] t = new int[0];
	
	/**
	 * La ligne suivante affiche quelque chose de la forme [I@56ab7864.
	 * Les symboles [I au début insiquent qu'il s'agit d'un tableau
	 * d'entiers ("[" pour tableau, "I" pour le type int). 
	 * Le symbole @ est un séparateur, et le nombre qui suit
	 * est une représentation de l'adresse du tableau dans le tas.
	 */
	System.out.println("La valeur de t est " + t);
	
	for(int i = 0; i < t.length; i++) {
	    System.out.print(t[i] + " ");
	}
	System.out.println();
	
	
	/**
	 * On déclare maintenant un tableau bidimensionnel.
         * Il s'agit en fait d'un abus de langage, puisque s n'est pas 
         * nécessairement une matrice rectangulaire,
         * mais comme nous le verrons par la suite, une référence de 
         * tableau de références de tableaux d'entiers.
	 */
	int[][] s;
	
	
	/** Si on décommente la ligne suivante, on obtient une erreur de compilation.
	 *     Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
	 *         The local variable s may not have been initialized
	 * Java n'autorise pas d'utiliser des variables qui n'ont pas été initialisées.
	 */
	//System.out.println("La valeur de s est " + s);
	
	/** L'initialisation de la variable s peut se faire de différentes manières.
	 *  (I) Par étape. Par exemple, la ligne ci-dessous alloue la mémoire nécessaire 
	 *  pour un tableau contenant 3 références vers des tableaux d'entiers.	
	 */
	s = new int [3][];
	
	/** L'affichage produit par l'instruction suivante est de la forme 
	 * [[I@57ba5734. Les symboles [[I au début indiquent qu'il s'agit d'un
	 * tableau de tableaux d'entiers (I pour le type int).
	 */
	System.out.println("La valeur de s est " + s);
	
	/** Que pensez-vous que sera affiché après l'exécution 
	 * de la boucle for ?
	 */
	for(int i = 0; i < s.length; i++) {
	    System.out.println("La valeur de s[" + i + "] est " + s[i]);
	}
	
	/** En revanche, si l'on décommente la ligne en dessous où l'on appelle la 
	 * fonction afficher, on obtient une erreur de la forme :
	 *     Exception in thread "main" java.lang.NullPointerException
	 *	    at TestTableaux.main(TestTableaux.java:23)
	 * Les sous-tableaux du tableau s n'ont pas encore eté initialisés.
	 */
	//afficher(s);
	
	/** On peut affecter les références ainsi obtenues par toute instruction 
	 * permettant d'obtenir une valeur du bon type, c'est-à-dire, dans ce cas,
	 *  des tableaux d'entiers.
	 */
	s[0] = new int[3];
	s[1] = new int[5];
	s[2] = new int[4];
	
	/** Que se passe-t-il si on décommente la ligne suivante ?
	 */
	//afficher(s);
	
	/** On peut changer les valeurs dans le tableau désigné par s[0]
	 */
	for(int i = 0; i < s[0].length; i++) {
	    s[0][i] = 2 * i;
	}
	afficher(s);
	
	/** Une autre manière d'affecter la référence s[0] est d'utiliser une
	 *  autre valeur du même type qui a déjà été créée.
	 */
	int[] u = {1, 2, 3, 4, 5};
	s[0] = u;
	afficher(s);
	
	
	/** II) La deuxième façon d'initialiser une variable de type int [][] 
	 * est comme une structure de type matrice, c'est-à-dire un tableau 
	 * rectangulaire bi-dimensionnel. Par exemple ci-dessous, nous avons 
	 * affecté la mémoire pour trois tableaux, chacun contenant deux entiers 
	 * initialisés avec la valeur 0.
	 */
	int [][] v = new int[3][2];
	afficher(v);
	
	/** III) La troisième façon d'initialiser une variable de type int [][] 
	 * est de partager une référence du même type.
	 * Attention : cela ne crée pas un nouveau tableau, on a simplement copié
	 * la référence vers le tableau v dans la variable w.
	 * Toute modification de w sera répercutée sur v, et inversement.
	 */
	int [][]  w = v;
    }
}
