public class Case {
    private boolean couleur;
    private Piece piece;

    public void setCouleur(boolean c){
        this.couleur = c;
    }

    public Piece getPiece(){
        return this.piece;
    }

  public void setPiece(Piece p){
        this.piece = p;
    }

    public boolean estVide(){
        if(this.piece != null){
            return false;
        }else{
            return true;
        }
    }

    public void remplirPiece(Piece p){
        this.piece = p;
    }

    public void enleverPiece(){
        this.piece = null;
    }

    public String toString(){
        if(estVide()){
            if(this.couleur){
                return ".";
            }else{
                return "#";
            }
        }else{
            return (this.piece.toString()).charAt(0) + "";
        }
    }

}
