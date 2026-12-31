public class Cercle {
    Point centre;
    int rayon;

    // Variables : p dans [SP-3], r dans [SP-2]
    public Cercle (Point p, int r) {  // 400: malloc R0, 2
        this.centre = p;              // 401: move [R0], [SP-3]
        this.rayon = r;               // 402: move [R0+1], [SP-2]
    }                                 // 403: ret

    // Variables : this dans [SP-5], p dans [SP-4], dx dans [SP-2], dy dans [SP-1]
    public boolean contient (Point p) {
        // 500: add SP, SP, 2    // Réserver l'espace mémoire pour 2 variables
        int dx = this.centre.x - p.x;   // 501, 502, 503: charger this, this.centre, et p dans des registres.
                                        // 504: sub
        int dy = this.centre.y - p.y;   // 505: sub
        return dx * dx + dy * dy <= this.rayon * this.rayon;
            // 506-509: 3 multiplications, 1 addition
            // On va encoder true par 1, et false par 0
            // Donc on traduit le reste par :
            // 510-515: "if truc <= machin return 1 else return 0"
    }
}

/* Traduction en assembleur

// Constructeur
400: malloc R0, 2
401: move [R0], [SP-3]
402: move [R0+1], [SP-2]
403: ret

// Méthode contient
500: add SP, SP, 2
501: move R0, [SP-5]  // R0 = this
502: move R1, [R0]    // R1 = this.centre
503: move R2, [SP-4]  // R2 = p
504: sub [SP-2], [R1], [R2]      // dx = centre.x - p.x
505: sub [SP-1], [R1+1], [R2+1]  // dy = centre.y - p.y
506: mul R1, [SP-2], [SP-2]      // R1 = dx * dx
507: mul R2, [SP-1], [SP-1]      // R2 = dy * dy
508: mul R3, [R0+1], [R0+1]      // R3 = this.rayon * this.rayon
509: add R4, R1, R2              // R4 = dx * dx + dy * dy
510: jump_g R4, R3, 513
511: move R0, 1  // 1 = true
512: jump 514
513: move R0, 0  // 0 = false
514: pop 2
515: ret

*/