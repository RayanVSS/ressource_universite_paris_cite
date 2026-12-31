public class Syracuse {
    public static void main(String[] args) {
        int n = 27;                 // 0: variable n stockée dans R0
        int count = 0;              // 1: variable count stockée dans R1
        while (n != 1) {            // 2: jump_eq
            System.out.println(n);  // 3: println
            if (n % 2 == 0) {       // 4 et 5: calcul modulo puis jump_neq
                n = n / 2;          // 6: div
            }                       // 7: jump
            else {
                n = 3 * n + 1;      // 8 et 9: mul puis add
            }
            count++;                // 10: add
        }                           // 11: jump
        System.out.println(n);      // 12: println
        System.out.println("Nombre d'étapes : " + count); // 13: println
    }                               // 14: halt
}

/** Traduction en pseudo-assembleur

0: move R0, 27
1: move R1, 0
2: jump_eq R0, 1, 12
3: println R0
4: mod R2, R0, 2
5: jump_neq R2, 0, 8
6: div R0, R0, 2
7: jump 10
8: mul R2, R0, 3
9: add R0, R2, 1
10: add R1, R1, 1
11: jump 2
12: println R0
13: println ("Nombre d'étapes : " + R1)
14: halt

 Essayez sur l'émulateur :
 https://www.irif.fr/~ledent/teaching/ci2/

*/
