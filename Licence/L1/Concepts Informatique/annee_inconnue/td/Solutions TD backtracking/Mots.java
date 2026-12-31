
import java.util.*;

public class Mots {

    public static String sol = "";
    public static char[] alphabet = {'a', 'b', 'c'};

    public static LinkedList<Character> possibles () {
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
	    if (ok) {res.add(c);}
	}
	return res;
    }

    // generate(n) génère un mot sans carré de longueur n
    // La fonction renvoie true si une solution a été trouvée, false sinon
    // On s'arrête dès la première solution trouvée
    public static boolean generate (int n) {
	if (sol.length() >= n) {
	    System.out.println(sol);
	    return true;
	} else {
	    for (char c : possibles()) {
		sol = sol + c;
		if (generate(n)) {return true;}
		sol = sol.substring(0, sol.length()-1);
	    }
	}
	return false;
    }

    // Utilisation : java Mots 100
    public static void main (String[] args) {
	generate(Integer.valueOf(args[0]));
    }

}
