package config.items;

import Tiles.TilesManager;
import config.personnage.Maison;
import config.personnage.PersonnageControle;
import main.GameManager;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Random;

public class Item {

    private  int x,y;
    public static int tempSpawn = 200;
    public static int compteurSpawn = 0;
    public static final int nombreMax = 15;

    protected BufferedImage image;

    public Item( ){
        position();

    }



    public void position(){
            Random random = new Random();

            int positionX = random.nextInt(26);
            int positionY = random.nextInt(26);
            while(TilesManager.mapTileNum[positionX][positionY] != 1 && TilesManager.mapTileNum[positionX][positionY] != 2 ){
                positionX = random.nextInt(26);
                positionY = random.nextInt(26);

            }

            x = positionX *GameManager.tileSize;
            y = positionY* GameManager.tileSize;

    }

    public void drawItem(Graphics2D graphics2D){
        graphics2D.drawImage(image,x,y,GameManager.tileSize,GameManager.tileSize,null);

    }

    public static boolean toucher(Item item, PersonnageControle personnageControle){
        return (personnageControle.x <= (item.x + GameManager.tileSize) && personnageControle.x >= item.x &&
           personnageControle.y <= (item.y + GameManager.tileSize) && personnageControle.y >= item.y);

    }

    public static void updateItem(PersonnageControle personnageControle, ArrayList<Item> listItem){
        for(int i = 0; i<listItem.size();i++){
             if(toucher(listItem.get(i),personnageControle)){
                 Maison.gold  = Maison.gold + 4;
                 System.out.println("Gold : " + Maison.gold + ", HP : " + Maison.pv);

                 listItem.remove(i);


             }



        }

    }




}
