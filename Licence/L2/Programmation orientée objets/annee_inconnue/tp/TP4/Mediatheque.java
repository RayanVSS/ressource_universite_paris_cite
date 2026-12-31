import java.util.ArrayList;

public class Mediatheque {

    private ArrayList<Media> baseDeDonnees;

    public Mediatheque(){
        this.baseDeDonnees = new ArrayList<>();
    }

    public void ajouter(Media doc){
        for(int i= 0; i< baseDeDonnees.size();i ++){
            if(doc.plusPetit(baseDeDonnees.get(i))) {
                baseDeDonnees.add(i, doc);
                return;
                }
            }
        baseDeDonnees.add(doc);
    }

    public void tousLesLivres(){
        for(int i= 0; i< baseDeDonnees.size();i ++){
            if(baseDeDonnees.get(i) instanceof Livre){
                System.out.println(baseDeDonnees.get(i));
            }
        }
    }



    public static void main(String[] args) {
        Media a = new Media("Nimporte");
        Media b = new Media("TuVeuxQuoi");
        Media c = new Media("YaPasDePanneau");
        Media d = new Manga("Euhhhh", false);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        Mediatheque med = new Mediatheque();
        med.ajouter(d);
        med.ajouter(b);
        med.ajouter(c);
        med.ajouter(a);
        System.out.println(med.baseDeDonnees.toString());
        med.tousLesLivres();
    }
}
