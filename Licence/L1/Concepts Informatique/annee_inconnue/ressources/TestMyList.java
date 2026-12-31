public class TestMyList {

    // Variables : tab dans [SP-3], l dans [SP-2], i dans [SP-1]
    public static void main(String[] args) {
        int[] tab = {12, 7, 0, 14, 8, 2};
        MyList l = new MyList();
        for (int i = 0; i < tab.length; i++) {
            l.addSorted(tab[i]);
        }
        l.print();
    }
    /* Traduction en assembleur :
        0: malloc R0, 6
        1: move [R0], 12
        2: move [R0+1], 7
        3: move [R0+2], 0
        4: move [R0+3], 14
        5: move [R0+4], 8
        6: move [R0+5], 2
        7: push R0
        8: call 200
        9: push R0
        10: push 0
        11: jump_ge [SP-1], 6, 20
        12: move R1, [SP-3]  // R1 = tab
        13: move R2, [SP-1]  // R2 = i
        14: push [SP-2]   // l
        15: push [R1+R2]  // tab[i]
        16: call 500      // Appel de méthode l.addSorted(tab[i])
        17: pop 2
        18: add [SP-1], [SP-1], 1
        19: jump 11
        20: push [SP-2]  // l
        21: call 600     // Appel de méthode l.print()
        22: pop
        23: pop 3
        24: halt
    */
}
