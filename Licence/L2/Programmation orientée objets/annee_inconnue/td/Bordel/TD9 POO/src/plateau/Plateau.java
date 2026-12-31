package plateau;

import bateau.Boat;


import java.util.BitSet;

public class Plateau {
    int[][] grille = new int[10][10];
    Boat[][] boatG = new Boat[10][10];


    public boolean estVide(int i, int j){
        return(boatG[i][j] != null);
    }

    public boolean canChoose (int i, int j){
        return(grille[i][j] == 0 );
    }

    public void attack(int i, int j){

        if (canChoose(i,j)){
            if(estVide(i,j)){
                grille[i][j] = 1;
            }
            else{
                grille[i][j] = 2;

            }
        }
    }

    public boolean bateauDetruit(Boat b){
        int tmp = 0;
        for(int i = 0; i<boatG.length;i++){
            for (int j = 0; j<boatG[i].length;j++){
                if(boatG[i][j] == b && grille[i][j] == 2){
                    tmp++;
                }
            }
        }
        return tmp == b.longueur;
    }

    public void afficheBateauDetruit(Boat b) {
        for (int i = 0; i < boatG.length; i++) {
            for (int j = 0; j < boatG[i].length; j++) {
                if (boatG[i][j] == b) {
                    grille[i][j] = 3;
                }
            }
        }
    }


    public boolean ajoutBoatPossible(Boat b) {
       switch (b.direction){
           case "right" : return b.position[1] + b.longueur <= grille[0].length -1;
           case "left" : return b.position[1] - b.longueur >= 0;
           case "up" : return b.position[0] + b.longueur <= grille.length -1;
           case "down" : return b.position[0] - b.longueur >= 0;
       }
       return false;
    }

    


}
