public class SyracuseRevisite {

    // Variables : n dans [SP-2]
    public static int nextStep (int n) {
        if (n % 2 == 0) {   // 200,201: calcul modulo, puis jump_neq
            return n / 2;   // 202: div, résultat placé dans R0
                            // 203: ret
                            // 204: jump ? En fait inutile à cause du ret
        } else {
            return 3 * n + 1;  // 205,206: mul et add, résultat placé dans R0
        }                      // 207: ret
    }

    // Variables : start dans [SP-4], u dans [SP-2], counter dans [SP-1]
    public static void syracuse (int start) {
        int u = start;        // 100: push
        int counter = 0;      // 101: push
        while (u != 1) {      // 102: jump_eq
            System.out.print(u + ", "); // 103: print        
            u = nextStep(u);  // 104: Empiler l'argument
                              // 105: call 200 (la valeur de retour sera dans R0)
                              // 106: Dépiler l'argument
                              // 107: Stocker le résultat dans u
            counter++;        // 108: add
        }                     // 109: jump
        System.out.println(u); // 110: println
        System.out.println("Valeur 1 atteinte après " + counter + " étapes."); // 111: println
    }  // 112,113: Dépiler les deux variables u et counter, puis ret

    public static void main(String[] args) {
        syracuse(15);  // 0: empiler l'argument de la fonction
                       // 1: call 100
                       // 2: dépiler l'argument
    }                  // 3: halt
}


/* Traduction en pseudo-assembleur :

// Fonction main
0: push 15
1: call 100
2: pop
3: halt

// Fonction syracuse(start)
100: push [SP-2]  // variable u = start. Attention, start est dans [SP-2] au départ
101: push 0       // variable count = 0
102: jump_eq [SP-2], 1, 110
103: print ([SP-2] + ", ")
104: push [SP-2]
105: call 200
106: pop
107: move [SP-2], R0
108: add [SP-1], [SP-1], 1
109: jump 102
110: println [SP-2]
111: println ("Valeur 1 atteinte après " + [SP-1] + " étapes.")
112: pop 2
113: ret

// Fonction nextStep(n)
200: mod R1, [SP-2], 2
201: jump_neq R1, 0, 205
202: div R0, [SP-2], 2
203: ret
// 204: jump 207  // Ligne inutile car inatteignable
205: mul R0, 3, [SP-2]
206: add R0, R0, 1
207: ret

Essayez sur l'émulateur :
https://www.irif.fr/~ledent/teaching/ci2/

 */
