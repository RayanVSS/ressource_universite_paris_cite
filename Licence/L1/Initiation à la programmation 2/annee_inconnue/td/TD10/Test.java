public class Test
{
	public static void main(String[] args)
	{
		Noeud n8 = new Noeud("n8", null, null);
		Noeud n7 = new Noeud("n7", null, null);
		Noeud n6 = new Noeud("n6", n7, n8);
		Noeud n5 = new Noeud("n5", null, null);
		Noeud n4 = new Noeud("n4", n5, null);
		Noeud n3 = new Noeud("n3", null, n6);
		Noeud n2 = new Noeud("n2", null, n4);
		Noeud n1 = new Noeud("n1", n3, null);
		Noeud n0 = new Noeud("n0", n1, n2);
		
		Arbre mon_arbre = new Arbre(n0);
		
		System.out.println("Testing:");
		
		System.out.println("Prefix:");
		
		mon_arbre.ap();
		
		System.out.println("Chemins:");
		
		System.out.println(mon_arbre.sousArbre("ggdg").getRacine());
		System.out.println(mon_arbre.sousArbre("ggdd").getRacine());
		System.out.println(mon_arbre.sousArbre("gggg").getRacine());
		System.out.println(mon_arbre.sousArbre("dg").getRacine());
		System.out.println(mon_arbre.sousArbre("ddg").getRacine());
		
		System.out.println("Echange de n2 et n3");
		
		String chemin_n3 = "gg";
		String chemin_n2 = "d";
		
		mon_arbre.echange(chemin_n3, chemin_n2);
		
		System.out.println("Prefix:");
		
		mon_arbre.ap();
		
		System.out.println("Chemins:");
		
		System.out.println(mon_arbre.sousArbre("ggdg").getRacine());
		System.out.println(mon_arbre.sousArbre("ggdd").getRacine());
		System.out.println(mon_arbre.sousArbre("gggg").getRacine());
		System.out.println(mon_arbre.sousArbre("dg").getRacine());
		System.out.println(mon_arbre.sousArbre("ddg").getRacine());
	}
}