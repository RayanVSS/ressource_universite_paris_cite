public class PlateauEchec {
    private int longueur;
    private int largeur;
    private Case[][] cases;

    public PlateauEchec(int lo ,int la){
        this.longueur = lo;
        this.largeur = la;
        this.cases = new Case[lo][la];
        for(int i = 0; i<this.cases.length -1;i++){
            for(int y = 0; y < this.cases[i].length -1 ;y++){
                cases[i][y] = new Case();
                if(i+y%2 == 0){
                    this.cases[i][y].setCouleur(false);
                }else{
                    this.cases[i][y].setCouleur(true);
                }
            }
        }
    }


    public boolean horsLimite(int x, int y){
        return !(x<=this.longueur && x>=0 && y<=this.largeur && y>= 0);
        }
    
    public Case getCase(int x, int y){
            return cases[x][y];

    }

    public void videCase(int x, int y){
        this.cases[x][y].setPiece(null);
    }

    public void remplirCase(int x, int y, Piece p){
        this.cases[x][y].setPiece(p);
    }
    


    

}
