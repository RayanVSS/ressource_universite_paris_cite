public class Main {
	public static void main ( String [] args )
	{
		Noeud a = new Noeud (6, null, new Noeud(8));
		Noeud b = new Noeud (9, new Noeud(2), a);
		Noeud c = new Noeud (5, b, null);
		Noeud d = new Noeud (1, new Noeud(4), null);
		Noeud e = new Noeud (7, new Noeud(0), d);
		Noeud f = new Noeud (3, c, e);
		Arbre g = new Arbre (f);
		System.out.println("Affichage prefixe:");
		g.affichePrefixe();
		System.out.println("Affichage infixe:");
		g.afficheInfixe();
		System.out.println("Affichage suffixe:");
		g.afficheSuffixe();
		System.out.println("Nombre des noeuds:");
		System.out.println(g.nbDeNoeuds());
		System.out.println("Somme des etiquettes des noeuds:");
		System.out.println(g.somme());
		System.out.println("Le profondeur d'Arbre:");
		System.out.println(g.profondeur());
		System.out.println("Est-ce qu'il existe la valeur 5 dans les etiquettes de cet Arbre?");
		System.out.println(g.recherche(5));
		
		System.out.println("Arbre copie essaie(D'abord original puis la copie):");
		Arbre copie = new Arbre(g);
		
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Affichages prefixe:");
		g.affichePrefixe();
		System.out.println("+----------------------------+");
		copie.affichePrefixe();
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Affichages infixe:");
		g.afficheInfixe();
		System.out.println("+----------------------------+");
		copie.afficheInfixe();
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Affichages suffixe:");
		g.afficheSuffixe();
		System.out.println("+----------------------------+");
		copie.afficheSuffixe();
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Nombres des noeuds:");
		System.out.println(g.nbDeNoeuds());
		System.out.println("+----------------------------+");
		System.out.println(copie.nbDeNoeuds());
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Sommes des etiquettes des noeuds:");
		System.out.println(g.somme());
		System.out.println("+----------------------------+");
		System.out.println(copie.somme());
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Les profondeurs d'Arbre:");
		System.out.println(g.profondeur());
		System.out.println("+----------------------------+");
		System.out.println(copie.profondeur());
		System.out.println("+--------------------------------------------------------+");
		System.out.println("Est-ce qu'il existe la valeur 5 dans les etiquettes de ces Arbre?");
		System.out.println(g.recherche(5));
		System.out.println("+----------------------------+");
		System.out.println(copie.recherche(5));
	}
}
