import java.util.List;//import List

public class Test 
{
    public static void main(String[] args) 
    {
		//Thanks to ChatGPT I didn't have to lose my sanity to have these tests
		//Uncomment to use the tests, be careful to use 1 comment block at a time
		
		
		/*
        // Create an example tree
        Noeud n1 = new Noeud("A", 
		new Noeud("B", new Noeud("D"), new Noeud("E", new Noeud("H"), new Noeud("I")))
		, new Noeud("C", new Noeud("F"), new Noeud("G")));
		
        
        Arbre arbre = new Arbre(n1);
        
        // Test the copie() method
        Arbre arbreCopie = arbre.copie();
		
        System.out.println("Original tree: " + arbre);
        arbre.afficheP();
		System.out.println("Copied tree: " + arbreCopie);
        arbreCopie.afficheP();
		
        // Test the generation() method
        List<Arbre> arbres = Arbre.generation(3);
        System.out.println("Generated trees:");
        for (Arbre a : arbres) 
        {
			System.out.println("+---------------------------------+");
            a.afficheP();
        }
		*/
		
		/*
		Noeud n1 = new Noeud("A");
		Noeud n2 = new Noeud("B");
		Noeud n3 = new Noeud("C", n1, n2);
		Noeud n4 = new Noeud("C", n1, n2);
		Noeud n5 = new Noeud("D", n3, n4);
		Noeud n6 = new Noeud("E");
		Noeud n7 = new Noeud("F", n5, n6);

		Arbre a1 = new Arbre(n3);
		Arbre a2 = new Arbre(n4);
		Arbre a3 = new Arbre(n5);
		Arbre a4 = new Arbre(n7);
		Arbre a5 = new Arbre();

		// Test Noeud.similaire
		System.out.println(n3.similaire(n4)); // expected output: true
		System.out.println(n3.similaire(n5)); // expected output: false
		System.out.println(n5.similaire(n7)); // expected output: false
		System.out.println(n3.similaire(null)); // expected output: false

		// Test Arbre.similaire
		System.out.println(a1.similaire(a2)); // expected output: true
		System.out.println(a1.similaire(a3)); // expected output: false
		System.out.println(a3.similaire(a4)); // expected output: false
		System.out.println(a5.similaire(a5)); // expected output: true
		System.out.println(a1.similaire(null)); // expected output: false
		*/
		
		
		/*
		// Test for array2Tree() function
		int[] arr = {1, 2, 3, -1, -1, 4, 5};
		Arbre tree = Arbre.array2Tree(arr);
		assert(tree.getRacine().getContent().equals("1"));
		assert(tree.getRacine().getFG().getContent().equals("2"));
		assert(tree.getRacine().getFD().getContent().equals("3"));
		assert(tree.getRacine().getFG().getFG() == null);
		assert(tree.getRacine().getFG().getFD() == null);
		assert(tree.getRacine().getFD().getFG().getContent().equals("4"));
		assert(tree.getRacine().getFD().getFD().getContent().equals("5"));
		assert(tree.getRacine().getFD().getFG().getFG() == null);
		assert(tree.getRacine().getFD().getFG().getFD() == null);

		// Test for hauteur() function
		int[] arr2 = {1, 2, 3, -1, -1, 4, 5};
		Arbre tree2 = Arbre.array2Tree(arr2);
		assert(tree2.hauteur() == 3);

		int[] arr3 = {1, 2, 3, -1, -1, -1, -1};
		Arbre tree3 = Arbre.array2Tree(arr3);
		assert(tree3.hauteur() == 2);

		int[] arr4 = {1, -1, -1};
		Arbre tree4 = Arbre.array2Tree(arr4);
		assert(tree4.hauteur() == 1);

		// Test for tree2Array() function
		int[] arr5 = {1, 2, 3, -1, -1, 4, 5};
		Arbre tree5 = Arbre.array2Tree(arr5);
		int[] result = tree5.tree2Array();
		assert(result[0] == 1);
		assert(result[1] == 2);
		assert(result[2] == 3);
		assert(result[3] == -1);
		assert(result[4] == -1);
		assert(result[5] == 4);
		assert(result[6] == 5);
		assert(result[7] == -1);
		*/
    }
}
