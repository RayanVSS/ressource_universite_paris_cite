public class Piece {
    private boolean couleur;
    private String nom;

    public Piece(boolean c, String n){
        this.couleur = c;
        this.nom = n;
    }

    public String toString(){
        if(this.couleur){
            return this.nom.toLowerCase();
        }else{
            return this.nom;
        }


    }
    public String getNom(){
        return this.nom;
    }




}
