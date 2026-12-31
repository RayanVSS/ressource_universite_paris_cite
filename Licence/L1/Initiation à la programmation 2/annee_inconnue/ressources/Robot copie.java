public class Robot{
    private final char nom;
    private int energie;
    private final String texte;

    public Robot (char nom, String texte){
        this.nom = nom;
        this.energie= 10 + (int)(Math.random()*11);
        this.texte=texte;
    }


    public String description(){

        return "Robot "+ nom+ " dit "+ texte + " quand il parle et a "+ energie + " points d'énergie. ";
    }



}