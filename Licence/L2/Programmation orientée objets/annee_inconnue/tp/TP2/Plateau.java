import java.util.Random;


public class Plateau {
    
    private int hauteur;
    private int largeur;
    private int nbMines;
    private int nbDrapeaux;
    private boolean[][] mines; //l'enplacement des mines
    private int [][] etats; //0= cachés; 1 = drapeau; 2 révélée
    private int[][] adja; //nombre de mine a cotée de chaque case


    public Plateau(int ha, int la, int mi){
        this.hauteur = ha;
        this.largeur = la;
        this.nbMines = mi;
        this.nbDrapeaux = 0;
        this.mines = new boolean[ha+2][la+2];
        this.etats = new int[ha+2][la+2];
        this.adja = new int[ha+2][la+2];

        ajouteMinesAlea();
        calculeAdjacence();


    }

    private void ajouteMinesAlea(){
        int a;
        int b;
        Random p = new Random();
        for (int i = 0; i<nbMines;i++){
            a = 1 + p.nextInt(hauteur);
            b = 1 + p.nextInt(largeur);
            //Si il y a pas de mine alors je rajoute
            if(this.mines[a][b]= true){
                this.mines[a][b] = true;
            //sinon jusqu'a trouver une case false je rend true
            }else{

            while(this.mines[a][b]){
              a = 1 + p.nextInt(hauteur);
              b = 1 + p.nextInt(largeur);
                }
            this.mines[a][b] = true;
            }

        }

    }

    public void nbrAdja(int h,int l){
        //tout les adjacsent a droite
        adja[h-1][l-1] =adja[h-1][l-1] + 1;
        adja[h-1][l] = adja[h-1][l] + 1;
        adja[h-1][l+1] = adja[h-1][l+1] + 1;

        //en haut en bas de la mine
        adja[h][l-1] = adja[h][l-1] + 1;
        adja[h][l+1] = adja[h][l+1] + 1 ;

        //tout a droite
        adja[h+1][l-1] = adja[h+1][l-1] + 1;
        adja[h+1][l] = adja[h+1][l] + 1;
        adja[h+1][l+1] = adja[h+1][l+1] + 1;

    }


    private void calculeAdjacence(){
         //Pour aller sur toute les cases du tableau
        for(int i = 1; i < hauteur;i++){
            for(int y = 1; y < largeur;y++){

                //Si c'est présent on rajoue 1 a chaque case adjacsente
                if(mines[i][y]){
                    nbrAdja(i,y);
                }

            }
        }

        //Je vais mettre a -1 les cases en dehors du tableau et les mines
        for(int k = 1; k < hauteur;k++){
            for(int h = 1; h < largeur;h++){
                if(mines[k][h]){
                    this.adja[k][h] = this.adja[k][h] -2;
                }
            }
        }
        for(int u = 0;u<hauteur+2;u++){
            this.adja[0][u] = this.adja[0][u]  -1;
            this.adja [hauteur+1][u]= this.adja [hauteur+1][u] -1;
        }
        for(int v = 0;v<largeur+2;v++){
            this.adja[0][v] = this.adja[0][v] -1;
            this.adja [hauteur+1][v]= this.adja [hauteur+1][v] -1;
         }

    }


    public void afficheTout(){
        //Je fait deux bloucles for qui affichent toute les cases du plateau du jeu dans ajac tout en affichant * a la place de -2 pour les bombes
      for(int i = 1; i < hauteur;i++){
            for(int y = 1; y < largeur;y++){
                
                if(this.adja[i][y] == -2){
                    System.out.print("* ");
                }else{
                    System.out.print(this.adja[i][y]+" ");
                }

            }
        
        System.out.println("\n");
        }



    }








}










