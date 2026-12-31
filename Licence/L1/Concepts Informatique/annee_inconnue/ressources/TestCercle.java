public class TestCercle {

    // Variables : p1 dans [SP-3], c dans [SP-2], p2 dans [SP-1]
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);    // 0-4: appel du constructeur, puis push R0
        Cercle c = new Cercle(p1, 3);  // 5-9: idem
        Point p2 = new Point(2, 2);    // 10-14: idem
        System.out.println(c.contient(p2) + "toto"); // 15-19: appel de méthode, puis print
    }                                  // 20-21: pop 3, puis halt
}

/* Traduction du main :

0: push 0
1: push 0
2: call 100
3: pop 2
4: push R0
5: push [SP-1]
6: push 3
7: call 400
8: pop 2
9: push R0
10: push 2
11: push 2
12: call 100
13: pop 2
14: push R0
15: push [SP-2]  // c
16: push [SP-2]  // p2 : Attention, le SP s'est décalé 
17: call 500
18: pop 2
19: jump_eq R0, 0, 22
20: println "true"
21: halt
22: println "false"
23: halt

*/