package bateau;

public class Boat {

    public final int longueur;
    public final String nom;
    public String direction;
    public int[] position = new int[2];



    public Boat(int i, int j, String d,String n, int l){
        this.position[0] = i;this.position[1] = j;
        this.direction = d;
        this.nom = n;
        this.longueur = l;
    }
}
