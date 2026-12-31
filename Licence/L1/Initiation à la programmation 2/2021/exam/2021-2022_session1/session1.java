public class session1
{
	public static void main(String[] args)
	{
		Arbre arbre1 = new Arbre();
		assert(arbre1.arbreAnid() == false);

		Noeud feuille1 = new Noeud(true, 0, null, null);
		Noeud feuille2 = new Noeud(false, 0, null, null);
		Noeud feuille3 = new Noeud(true, 0, null, null);
		Noeud feuille4 = new Noeud(false, 0, null, null);
		Noeud noeud1 = new Noeud(false, 0, feuille1, feuille2);
		Noeud noeud2 = new Noeud(true, 0, null, null);
		Noeud noeud3 = new Noeud(false, 0, feuille3, feuille4);
		Noeud racine = new Noeud(false, 0, noeud1, noeud2);
		racine.setFilsD(noeud3);
		Arbre arbre2 = new Arbre();
		arbre2.setSommet(racine);
		assert(arbre2.arbreAnid() == true);

		Noeud feuille5 = new Noeud(false, 0, null, null);
		Noeud feuille6 = new Noeud(true, 0, null, null);
		Noeud feuille7 = new Noeud(false, 0, null, null);
		Noeud feuille8 = new Noeud(true, 0, null, null);
		Noeud noeud4 = new Noeud(false, 0, feuille5, feuille6);
		Noeud noeud5 = new Noeud(false, 0, feuille7, feuille8);
		Noeud racine2 = new Noeud(false, 0, noeud4, noeud5);
		Arbre arbre3 = new Arbre();
		arbre3.setSommet(racine2);
		assert(arbre3.arbreAnid() == false);
		
		B b5 = new B(5, null);
		B b4 = new B(4, b5);
		B b3 = new B(3, b4);
		B b2 = new B(2, b3);
		B b1 = new B(1, b2);
		A a = new A(b1);
		a.affichePastMilieu(); // should output 3

		b3 = new B(3, null);
		b2 = new B(2, b3);
		b1 = new B(1, b2);
		a = new A(b1);
		a.affichePastMilieu(); // should output 2

		b1 = new B(1, null);
		a = new A(b1);
		a.affichePastMilieu(); // should output 1

		a = new A(null);
		a.affichePastMilieu(); // should do nothing
		
		
		// Test case 1: empty list
		A list1 = new A(null);
		System.out.println(list1.isListe()); // expected output: true

		// Test case 2: list with only one element
		B node2 = new B(1, null);
		A list2 = new A(node2);
		System.out.println(list2.isListe()); // expected output: true

		// Test case 3: well-formed list 
		B node3a = new B(0, null);
		B node3b = new B(1, node3a);
		B node3c = new B(2, node3b);
		A list3 = new A(node3c);
		System.out.println(list3.isListe()); // expected output: true BUT SOMEHOW I ALWAYS GET FALSE

		// Test case 4: malformed list with a loop
		B node4a = new B(0, null);
		B node4b = new B(1, node4a);
		B node4c = new B(2, node4b);
		node4a.setNext(node4c); // create a loop in the list
		A list4 = new A(node4c);
		System.out.println(list4.isListe()); // expected output: false
	}
}