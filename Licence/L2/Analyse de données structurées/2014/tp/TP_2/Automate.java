
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Automate extends HashSet<Etat> {

    private Etat init;

    public Automate(Etat e) {
        super();
        this.init = e; 
        this.ajouteEtatRecursif(e);
    }
    
    @Override
    public String toString() {
        String s = "" + this.size() + " etats\n\n";
        for (Etat e : this) {
            s += e.toString() + "\n";
        }
        return s;
    }

    //exo 3
    boolean ajouteEtatSeul(Etat e) {
    	// c'est à toi!
        return false;
    }
    
    //exo 4
    boolean ajouteEtatRecursif(Etat e) {
    	// c'est à toi!
        return false;
    }

    //exo 6 (plus partie etat)
    boolean accepte(String s) {
        // c'est à toi!
        return false;
    }

   
    
    //exo 7 (plus partie etat)
    boolean facteur(String s) {
        // c'est à toi!
    	return false;
    }
    
    //exo 8
    int[] motif(String s){
        // c'est à toi!
       	return null;
    }
    
    //exo 9
    String replace(String a_remplacer, String remplacant){
        // c'est à toi!
    	return null;
    }
}

