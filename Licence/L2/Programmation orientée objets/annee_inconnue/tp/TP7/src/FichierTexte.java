import java.util.Scanner;

public class FichierTexte extends Element implements Affichage,Editable{

    String contenu;
    public FichierTexte(String c){
        this.contenu = c;
    }
    @Override
    public String getType() {
        return "Texte";
    }

    public void afficher(){
        System.out.println(contenu);
    }

    @Override
    public void editer(Scanner sc, boolean echo) {
        String tmp = "";
        this.contenu = "";
        while(sc.hasNextLine()){
            tmp = sc.nextLine();
            if(!(tmp.equals("."))){
                contenu = contenu + tmp + "\n";
                if(echo){
                    System.out.println(tmp);
                }
            }else{
                return;
            }
        }
    }
}
