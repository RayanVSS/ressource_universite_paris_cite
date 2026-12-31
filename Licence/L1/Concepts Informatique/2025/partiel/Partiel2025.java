public class Partiel2025 {
    // Variables : a dans [SP-3], counter dans [SP-1]
    public static void f(int a) {
        int counter = 0;              // Ligne 100
        while (g(a, 50) >= 0) {       // Lignes 101, 102, 103, 104, 105
            counter++;                // Ligne 106
            a += counter;             // Ligne 107
        }                             // Ligne 108
        System.out.println(counter);  // Ligne 109
    }                                 // Lignes 110, 111

    // Variables : m dans [SP-3], n dans [SP-2]
    public static int g(int m, int n) {
        return (n - m * m);  // Lignes 200, 201
    }                        // Ligne 202

    // Variables : n dans [SP-2], k dans [SP-1]
    public static void main(String[] args) {
        int n = 5;                    // Ligne 0
        for (int k = 0; k < n; k++) { // Lignes 1, 2, 7
            f(k + 1);                 // Lignes 3, 4, 5, 6
        }                             // Ligne 8
    }                                 // Lignes 9, 10
}

/* Traduction Assembleur :

0: push 5
1: push 0
2: jump_ge [SP-1], [SP-2], 9
3: add R0, [SP-1], 1
4: push R0
5: call 100
6: pop
7: add [SP-1], [SP-1], 1
8: jump 2
9: pop 2
10: halt
100: push 0
101: push [SP-3]
102: push 50
103: call 200
104: pop 2
105: jump_l R0, 0, 109
106: add [SP-1], [SP-1], 1
107: add [SP-3], [SP-3], [SP-1]
108: jump 101
109: println [SP-1]
110: pop
111: ret
200: mul R0, [SP-3], [SP-3]
201: sub R0, [SP-2], R0
202: ret

*/