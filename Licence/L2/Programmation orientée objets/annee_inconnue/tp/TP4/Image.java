public class Image extends Media{

    private int largeur;
    private int longueur;

    public Image(String t, int la, int lo){
        super(t);
        this.largeur = la;
        this.longueur = lo;
    }
}
