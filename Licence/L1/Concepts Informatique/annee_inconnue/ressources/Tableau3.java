public class Tableau3 {

    // Variables : t = R0, m = R1
    public static void main(String[] args) {
        int[] t = new int[5];      // 0: malloc
        int[][] m = new int[3][];  // 1: malloc
        m[0] = t;                  // 2: move
        m[1] = new int[4];         // 3: malloc
        m[2] = m[0];               // 4: move
        m[2][3] = 99;              // 5,6: move (attention : 2 accès mémoire)
    }                              // 7: halt

    /* Traduction assembleur

    0: malloc R0, 5
    1: malloc R1, 3
    2: move [R1], R0
    3: malloc [R1+1], 4
    4: move [R1+2], [R1]
    5: move R3, [R1+2]    // On stocke m[2] dans R3 (c'est une adresse)
    6: move [R3+3], 99    // On stocke 99 dans m[2][3], c'est à dire à l'adresse R3+3
    7: halt
    
    */
}
