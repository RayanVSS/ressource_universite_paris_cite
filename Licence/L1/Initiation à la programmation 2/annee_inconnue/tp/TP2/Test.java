public class Test {
	//static: Quand qqch est defini statiquement dans un classe, ce qqch est même pour toutes les objets.
	//final: Sa valeur ne change jamais.
	public static void main ( String [] args ){
	Etudiant e1 = new Etudiant ( " Luke " , " Skywalker " , 8.25);
	Etudiant e2 = new Etudiant ( " Leia " , " Organa " , 11.75);
	System . out . println ( " nb ␣ d ’ etudiants : ␣ " + Etudiant . nombreDEtudiants );
	// nb d ’ etudiants : 2
	System . out . println ( " somme ␣ des ␣ notes : ␣ " + Etudiant . sommeDesNotes );
	// somme des notes : 20
	Etudiant e3 = new Etudiant (" Emirhan Faruk ", " Sagir", 20.0);
	System . out . println ( " nb ␣ d ’ etudiants : ␣ " + Etudiant . nombreDEtudiants );
	System . out . println ( " somme ␣ des ␣ notes : ␣ " + Etudiant . sommeDesNotes );
	e1.afficher();
	e2.afficher();
	e3.afficher();
	System.out.println(e1.estAdmis());
	System.out.println(e2.estAdmis());
	System.out.println(e3.estAdmis());
	System.out.println(Etudiant.moyenne());
	System.out.println(e1.meilleurQueLaMoyenne());
	System.out.println(e2.meilleurQueLaMoyenne());
	System.out.println(e3.meilleurQueLaMoyenne());
	e2 . modifierNote (19.5);
	e2 . afficher ();
	// Organa Leia : 19.5
	System . out . println ( " moyenne : ␣ " + Etudiant . moyenne ());
	// moyenne : 14
	// [ Si la promotion ne contient que Luke , Leia et vous avec 14.25]
	
	Trio best_trio = new Trio(e1, e2, e3);
	best_trio.premier().afficher();
	System.out.println(best_trio.classement(" Luke " , " Skywalker "));
	System.out.println(best_trio.classement(" Leia " , " Organa "));
	System.out.println(best_trio.classement(" Emirhan Faruk ", " Sagir"));
	}
}
