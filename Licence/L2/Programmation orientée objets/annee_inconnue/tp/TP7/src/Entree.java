class Entree {
    private Element element;
    private String nom;
    private Dossier parent;
    public Entree(Dossier p, String n, Element e) {
        this.element = e;
        this.nom = n;
        this. parent = p;
    }

    public String getNom() {
        return nom;
    }

    public Element getElement() {
        return element;
    }

    public String toString() {
        if(this.element == null){
            return "nom entrée vide";
        }else{
            return "nom " +this.element.getType();
        }
    }


    public void supprimer(){
        Dossier.supprimerContenu(this.parent.contenu,this);
    }

    public void remplacer(Element e){
        if(e.getType() == "Texte"){

        }

    }
}
