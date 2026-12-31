public class Tiny {
    public static void f() {
	System.out.println("Hello from f"); // ic = 500 : affichage; 
    }                                // ic = 501 : la sortie de l'appel de f


    public static void g() {
	f();                        // ic = 700 : appel à la fonction f
	                            // ic = 701 : retour apres l'appel à f
	System.out.println("Hello from g"); // ic = 702 : affichage; 
    }                               //ic = 703 : sortie du code de g;
    
    public static void main(String[] args) {
	f();                        // ic = 0 : appel à la fonction f
	                            // ic = 1 : retour après l'appel à f
	g();                        // ic = 2 : appel à g
	                            // ic = 3 : retour après l'appel à g
    }                               // ic = 4 : sortie du programme 
}
