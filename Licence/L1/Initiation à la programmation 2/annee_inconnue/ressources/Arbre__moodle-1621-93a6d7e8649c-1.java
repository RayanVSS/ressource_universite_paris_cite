public class Arbre {

    private Noeud racine;

    public Arbre() {
        this.racine = null;
    }

    public Arbre(Noeud racine) {
        this.racine = racine;
    }

    // =====================================================
    // Exercice 1
    // =====================================================

    // Retourne le nombre de noeuds contenant
    // une valeur strictement négative.
    public int nombreNoeudsNegatifs() {
        // À compléter
        return 0;
    }

    // =====================================================
    // Exercice 2
    // =====================================================

    // Retourne true si l'arbre est équilibré localement.
    // Pour chaque noeud, les hauteurs des sous-arbres
    // gauche et droit doivent différer d'au plus 1.
    public boolean estEquilibre() {
        // À compléter
        return false;
    }

    // =====================================================
    // Exercice 3
    // =====================================================

    // Retourne la somme des valeurs
    // contenues dans les feuilles de l'arbre.
    public int sommeFeuilles() {
        // À compléter
        return 0;
    }

    // =====================================================
    // Exercice 4
    // =====================================================

    // Retourne un plus long chemin strictement croissant
    // de la racine à une feuille.
    //
    // Le chemin est codé avec :
    // 'g' -> fils gauche
    // 'd' -> fils droit
    //
    // Retourne "" si aucun chemin valide n'existe.
    public String cheminStrictementCroissant() {
        // À compléter
        return "";
    }
}
