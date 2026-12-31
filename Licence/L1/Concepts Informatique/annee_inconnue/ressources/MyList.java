
public class MyList {

    private class Cellule {

        int element;      // Attribut element dans la case 0
        Cellule suivant;  // Attribut suivant dans la case 1

        // Variables : e dans [SP-3], s dans [SP-2]
        public Cellule(int e, Cellule s) {
            this.element = e;
            this.suivant = s;
        }
        /* Traduction en assembleur :
            100: malloc R0, 2         // Une Cellule contient 2 attributs = 2 cases mémoire.
            101: move [R0], [SP-3]    // R0.element = e
            102: move [R0+1], [SP-2]  // R0.suivant = s
            103: ret
        */
    }

    Cellule tete;  // Attribut tete dans la case 0

    public MyList() {
        this.tete = null;
    }
    /* Traduction en assembleur
        200: malloc R0, 1   // Une MyList contient 1 attribut = 1 case mémoire.
        201: move [R0], 0   // R0.tete = null  (null correspond à l'adresse 0)
        202: ret
    */

    // Variables : this dans [SP-3], elt dans [SP-2]
    public void addFirst(int elt) {
        this.tete = new Cellule(elt, tete);
    }
    /* Traduction assembleur :
        300: move R1, [SP-3]  // R1 = this
        301: push [SP-2]  // elt
        302: push [R1]    // this.tete
        303: call 100     // Appel du constructeur Cellule(elt, tete)
        304: pop 2
        305: move [R1], R0  // this.tete = Cellule(elt, tete)
        306: ret
    */

    // Variables : this dans [SP-4], elt dans [SP-3], c dans [SP-1]
    public void addLast(int elt) {
        if (this.tete == null) {
            this.tete = new Cellule(elt, null);
        } else {
            Cellule c = this.tete;
            while (c.suivant != null) {
                c = c.suivant;
            }
            c.suivant = new Cellule(elt, null);
        }
    }
    /* Traduction assembleur :
        400: push 0 // Espace sur la pile pour la variable c
        401: move R1, [SP-4]  // R1 = this
        402: jump_neq [R1], 0, 409
        403: push [SP-3]  // elt
        404: push 0       // null
        405: call 100     // Appel du constructeur Cellule(elt, null)
        406: pop 2
        407: move [R1], R0
        408: jump 419
        409: move [SP-1], [R1]
        410: move R2, [SP-1]   // R2 = c
        411: jump_eq [R2+1], 0, 414
        412: move [SP-1], [R2+1]
        413: jump 410
        414: push [SP-3]  // elt
        415: push 0       // null
        416: call 100     // Appel du constructeur Cellule(elt, null)
        417: pop 2
        418: move [R2+1], R0
        419: pop
        420: ret
    */

    // Variables : this dans [SP-5], elt dans [SP-4], c dans [SP-2], nouvelle dans [SP-1]
    public void addSorted(int elt) {
        if (this.tete == null || this.tete.element >= elt) {
            this.tete = new Cellule(elt, tete);
        } else {
            Cellule c = this.tete;
            while (c.suivant != null && c.suivant.element < elt) {
                c = c.suivant;
            }
            Cellule nouvelle = new Cellule(elt, c.suivant);
            c.suivant = nouvelle;
        }
    }
    /* Traduction en assembleur
        500: add SP, SP, 2    // Espace sur la pile pour les variables c et nouvelle
        501: move R1, [SP-5]  // R1 = this
        502: move R2, [R1]    // R2 = this.tete
        503: jump_eq R2, 0, 505
        504: jump_l [R2], [SP-4], 511
        505: push [SP-4]    // elt
        506: push R2        // tete
        507: call 100       // Appel du constructeur Cellule(elt, tete)
        508: pop 2
        509: move [R1], R0  // this.tete = Cellule(elt, tete)
        510: jump 524
        511: move [SP-2], R2
        512: move R3, [SP-2]  // R3 = c
        513: jump_eq [R3+1], 0, 518
        514: move R4, [R3+1]  // R4 = c.suivant
        515: jump_ge [R4], [SP-4], 518
        516: move [SP-2], R4
        517: jump 512
        518: push [SP-4]      // elt
        519: push [R3+1]      // c.suivant
        520: call 100         // Appel du constructeur Cellule(elt, c.suivant)
        521: pop 2
        522: move [SP-1], R0  // c = Cellule(elt, c.suivant)
        523: move [R3+1], [SP-1]
        524: pop 2
        525: ret
    */

    // Variables : this dans [SP-3], c dans [SP-1]
    public void print() {
        Cellule c = this.tete;
        while (c != null) {
            System.out.print(c.element + " ");
            c = c.suivant;
        }
        System.out.println();
    }
    /* Traduction assembleur :
        600: push 0  // Espace sur la pile pour la variable c
        601: move R1, [SP-3]  // R1 = this
        602: move [SP-1], [R1]
        603: jump_eq [SP-1], 0, 608
        604: move R2, [SP-1]  // R2 = c
        605: print ([R2] + " ")
        606: move [SP-1], [R2+1]
        607: jump 603
        608: println ()
        609: pop
        610: ret
    */

}
