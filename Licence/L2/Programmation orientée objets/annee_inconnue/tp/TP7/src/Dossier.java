import java.util.ArrayList;

public class Dossier extends Element{
    ArrayList<Entree> contenu;
    Entree parent;

    public Dossier(){
        this.contenu = null;
        this.parent = null;
    }

    public void setContenu(ArrayList<Entree> contenu) {
        this.contenu = contenu;
    }

    public void setParent(Entree parent) {
        this.parent = parent;
    }

    public static ArrayList<Entree> supprimerContenu(ArrayList<Entree> chaineE, Entree aSup){
        ArrayList<Entree> renvoie = new ArrayList<>(chaineE.size()-1);
        for(int i = 0; i< chaineE.size();i++){
            if(chaineE.get(i)!= aSup){
                renvoie.add(chaineE.get(i));
            }
        }
        return renvoie;

    }

    @Override
    public String getType() {
        return "Dossier";
    }
}
