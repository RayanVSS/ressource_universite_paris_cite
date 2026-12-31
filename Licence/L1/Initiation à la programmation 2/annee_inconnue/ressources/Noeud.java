public class Noeud{
    private int etiquette;
    private Noeud gauche;
    private Noeud droit;

    public Noeud (int etiquette, Noeud g, Noeud d){
        this.etiquette=etiquette;
        this.gauche=g;
        this.droit=d;
    }

    public Noeud (int etiquette){
        this (etiquette, null, null);
    }

    public static void main(String[] args) {
        Noeud n=new Noeud(0);
        System.out.println("Fin");
    }
}