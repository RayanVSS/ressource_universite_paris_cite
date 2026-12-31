public class Media {

    private String titre;
    static private int numero = 0;
    private int numeroMedia;
    public Media(String t){
        this.titre = t;
        this.numeroMedia = numero ;
        this.numero ++;

    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(){
        this.titre = titre;
    }

    public int getNumero(){
        return numeroMedia;
    }
    public String toString(){
        return "Titre :" + this.titre + " Numero : " + this.numeroMedia;
    }

    public boolean plusPetit(Media doc){
        if(!(doc instanceof Livre)) {
            return false;
        }
        return doc.numeroMedia < this.numeroMedia;

    }

}
