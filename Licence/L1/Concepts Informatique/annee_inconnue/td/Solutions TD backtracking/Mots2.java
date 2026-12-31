
import java.util.*;

public class Mots2 {

    /*  Une légère variante de la solution pour les mots sans carrés :
     *  On n'a plus de variable globale "sol" pour stocker la solution.
     *  À la place, on la donne en argument à la fonction "generate(sol, n)".
     */

    public static char[] alphabet = {'a', 'b', 'c'};

    public static LinkedList<Character> possibles (String sol) {
	LinkedList<Character> res = new LinkedList<Character>();
	for (char c : alphabet) {
	    String test = sol + c;
	    int n = test.length();
	    boolean ok = true;
	    for (int k = 1; k <= n/2; k++) {
		if (test.substring(n-k, n).equals(test.substring(n-2*k, n-k))) {
		    ok = false;    // On a trouvé un carré de longueur k
		}
	    }
	    if (ok) {
		res.add(c);
	    }
	}
	return res;
    }

    // generate(sol, n) génère un mot sans carré de longueur n, qui commence par la chaîne sol
    // La fonction renvoie null si aucune solution n'a été trouvée.
    public static String generate (String sol, int n) {
	if (sol.length() >= n) {
	    return sol;
	} else {
	    for (char c : possibles(sol)) {
		String result = generate(sol + c, n);
		if (result != null) {
		    return result;
		}
		//  Plus besoin ici de faire :   sol = sol.substring(0, sol.length()-1);
		//  La variable sol, qui est locale, n'a pas été modifiée
	    }
	}
	return null;
    }

    // Utilisation : java Mots2 100
    public static void main (String[] args) {
	int n = Integer.valueOf(args[0]);
	System.out.println(generate("", n));
    }

}
