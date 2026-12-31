public class Point {
    int x;
    int y;

    // Variables : x dans [SP-3], y dans [SP-2]
    public Point (int x, int y) {
        this.x = x;
        this.y = y;
    }
    /* Traduction du constructeur :
        100: malloc R0, 2
        101: move [R0], [SP-3]
        102: move [R0+1], [SP-2]
        103: ret
    */

    // Variables : p dans [SP-2]
    public static void afficher (Point p) {
        System.out.println("[" + p.x + ", " + p.y + "]");
    }
    /* Traduction en assembleur :
        200: move R0, [SP-2]
        201: println("[" + [R0] + ", " + [R0+1] + "]")
        202: ret
    */

    // Variables : p dans [SP-2]
    public void afficher () {
        System.out.println("[" + this.x + ", " + this.y + "]");
    }
    /* Traduction en assembleur :
        300: move R0, [SP-2]
        301: println("[" + [R0] + ", " + [R0+1] + "]")
        302: ret
    */

}

