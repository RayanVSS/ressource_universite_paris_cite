public class FibonacciRevisite {
        // Variables : n dans [SP-5], a dans [SP-4], b dans [SP-3], i dans [SP-2], next dans [SP-1]
	public static void main(String[] args) {
		int n = 12;             // 0: push
		int a = 0;              // 1: push
		int b = 1;              // 2: push
		for (int i = 1;         // 3: push
		                        // 4: push (pour le next)
		     i < n;             // 5: jump_ge
		     i++) {             // 9: add
		  int next = a + b;     // 6: add
		  a = b;                // 7: move
		  b = next;             // 8: move
		}                       // 10: jump
		System.out.println("fibo(" + n + ")=" + b); // 11: print
	}                               // 12: pop les variables
	                                // 13: halt
}

/* Traduction en pseudo-assembleur :

0: push 12                       // variable n stockée dans [SP-5]
1: push 0                        // variable a stockée dans [SP-4]
2: push 1                        // variable b stockée dans [SP-3]
3: push 1                        // variable i stockée dans [SP-2]
4: push 0                        // variable next stockée dans [SP-1]
5: jump_ge [SP-2], [SP-5], 11    // Tant que i < n
6: add [SP-1], [SP-4], [SP-3]    //    next = a + b
7: move [SP-4], [SP-3]           //    a = b
8: move [SP-3], [SP-1]           //    b = next
9: add [SP-2], [SP-2], 1         //    i++
10: jump 5                       // Fin tant que
11: print ("fibo(" + [SP-5] + ") = " + [SP-3])
12: pop 5                        // Pop les 5 variables locales
13: halt

Essayez dans l'émulateur :
https://www.irif.fr/~ledent/teaching/ci2/

*/
