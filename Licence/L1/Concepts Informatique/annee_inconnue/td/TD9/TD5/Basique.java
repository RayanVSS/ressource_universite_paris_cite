class Basique {
	static void h(){
		System.out.println("Entree h"); // ic = 100
		g (); // ic = 101 appel g
		 // ic = 102 point de retour de g
		System.out.println("Sortie h"); // ic = 103
	} // ic = 104 sortie de h
	static void g(){
		System.out.println("Entree g"); // ic = 200
		f (); // ic = 201 appel f
		 // ic = 202
		System.out.println("Sortie g"); // ic = 203
	} // ic = 204 sortie de g
	static void f(){
		System.out.println("Milieu f"); // ic = 300
	} // ic = 301 sortie de f
	public static void main(String[] args){
		System.out.println("Entree main"); // ic = 0
		f(); // ic = 1 appel f
		 // ic = 2 point de retour de f
		h(); // ic = 3 appel h
		 // ic = 4 point de retour de h
		System.out.println("Sortie main"); // ic = 5
	} // ic = 6 sortie main
}