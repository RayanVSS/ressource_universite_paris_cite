public class Main {
	
	public static Noeud test()
	{
		Noeud[] n = new Noeud[10];
		n[4] = new Noeud(4);
		n[1] = new Noeud(1, n[4], null);
		n[0] = new Noeud(0);
		n[7] = new Noeud(7, n[0], n[1]);
		n[8] = new Noeud(8);
		n[6] = new Noeud(6, null, n[8]);
		n[2] = new Noeud(2);
		n[9] = new Noeud(9, n[2], n[6]);
		n[5] = new Noeud(5, n[9], null);
		n[3] = new Noeud(3, n[5], n[7]);
		return n[3];
	}

	public static void main ( String [] args )
	{
		Noeud a = new Noeud (6, null, new Noeud(8));
		Noeud b = new Noeud (9, new Noeud(2), a);
		Noeud c = new Noeud (5, b, null);
		Noeud d = new Noeud (1, new Noeud(4), null);
		Noeud e = new Noeud (7, new Noeud(0), d);
		Noeud f = new Noeud (3, c, e);
		Arbre g = new Arbre (f);
		
		g.affichePenché();
		g.parcoursLargeur();
		System.out.println();
		g.parcoursLargeur2();
	}
}
