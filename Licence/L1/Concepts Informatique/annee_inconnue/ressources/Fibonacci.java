public class Fibonacci {

    // Variables :
    // n : R0
    // a : R1
    // b : R2
    // i : R3
    // next : R4
    public static void main(String[] args) {
        int n = 12;       // 0: move
        int a = 0;        // 1: move
        int b = 1;        // 2: move
        for (int i = 1;   // 3: move
            i < n;        // 4: jump_ge
            i++)          // 8: add
        {
            int next = a + b;  // 5: add
            a = b;             // 6: move
            b = next;          // 7: move
        }                      // 9: jump 4
        System.out.println("fibo(" + n + ")=" + b); // 10: print
    }                          // 11: halt

    /* Traduction en assembleur
    
    0: move R0, 12
    1: move R1, 0
    2: move R2, 1
    3: move R3, 1
    4: jump_ge R3, R0, 10
    5: add R4, R1, R2
    6: move R1, R2
    7: move R2, R4
    8: add R3, R3, 1
    9: jump 4
    10: println("fibo(" + R0 + ")=" + R2)
    11: halt
    
    */


}