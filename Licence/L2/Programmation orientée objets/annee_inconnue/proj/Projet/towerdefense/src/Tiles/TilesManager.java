package Tiles;
import main.GameManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TilesManager {
    //Ce qui nous peremt de gerer les pixels des Tiles, pour afficher les les images

    GameManager gameParametre;
    private  Tile[] tileMap;
    public static int mapTileNum[][];

    public TilesManager(GameManager gm){
          this.gameParametre = gm;
          this.tileMap = new Tile[10];

          mapTileNum = new int[gameParametre.colonneMapMax][gameParametre.ligneMapMax];
          getTilesImage(GameManager.carte);
          loadMap(GameManager.carte);
    }

    public void getTilesImage(int niveau) {

        for(int i = 0; i<tileMap.length;i++){
            tileMap[i] = new Tile();
        }

        try {
            //Initialisation des tiles de la map
            tileMap[0].image = ImageIO.read(getClass().getResourceAsStream("/Maps/Map"+niveau+"/Chemin.png"));
            tileMap[1].image = ImageIO.read(getClass().getResourceAsStream("/Maps/Map"+niveau+"/Decoration.png"));
            tileMap[2].image = ImageIO.read(getClass().getResourceAsStream("/Maps/Map"+niveau+"/Sol.png"));
            tileMap[3].image = ImageIO.read(getClass().getResourceAsStream("/Maps/Map"+niveau+"/EmplacementTour.png"));
            tileMap[4].image = ImageIO.read(getClass().getResourceAsStream("/Maps/Maison.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(int niveau){
        try{
            InputStream inputStream = getClass().getResourceAsStream("/level/map"+niveau+".txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));

            int colonne = 0;
            int ligne = 0;

            while (colonne < gameParametre.colonneMapMax && ligne < gameParametre.ligneMapMax){

                String line = br.readLine();

                while(colonne<gameParametre.colonneMapMax){

                    String[] numbers = line.split(" ");
                    int num = Integer.parseInt(numbers[colonne]);

                    mapTileNum[colonne][ligne] = num;
                    colonne++;
                }
                if(colonne == gameParametre.colonneMapMax){
                    colonne = 0;
                    ligne ++;
                }

            }
            br.close();
        }catch (Exception e){
            System.out.print(e);

        }
    }


    public void draw(Graphics2D graphics2D){

        int colonne = 0;
        int ligne = 0;
        int coordonneeX = 0;
        int coordonneeY = 0;

        while (colonne < gameParametre.colonneMapMax && ligne < gameParametre.ligneMapMax){

            int tileNum= mapTileNum[colonne][ligne];

            graphics2D.drawImage(tileMap[tileNum].image,coordonneeX,coordonneeY,gameParametre.tileSize, gameParametre.tileSize, null);
            colonne ++;
            coordonneeX += gameParametre.tileSize;
            if(colonne == gameParametre.colonneMapMax){
               colonne = 0;
               coordonneeX = 0;
               ligne ++;
               coordonneeY += gameParametre.tileSize;
            }

        }

    }


}

