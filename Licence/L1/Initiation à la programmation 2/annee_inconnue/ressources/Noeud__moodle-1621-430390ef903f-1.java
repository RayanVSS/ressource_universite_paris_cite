public class Noeud {

    int valeur;
    Noeud gauche;
    Noeud droit;

    public Noeud(int valeur) {
        this.valeur = valeur;
        this.gauche = null;
        this.droit = null;
    }
}