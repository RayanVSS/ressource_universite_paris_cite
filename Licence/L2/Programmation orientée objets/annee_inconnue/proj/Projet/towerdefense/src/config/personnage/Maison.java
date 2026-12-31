package config.personnage;

import main.Game;
import main.GameManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Maison {
    public static int gold;
    public BufferedImage image;
    public Rectangle hixtbox = new Rectangle(13* GameManager.tileSize,13*GameManager.tileSize,GameManager.tileSize,GameManager.tileSize);
    public static int pv;


    public Maison() {
        pv = 100;
        gold = 5;
        System.out.println("Gold : " + gold + ", HP : " + pv);

    }

    public static void degatRecu(int degat){
        if(pv - degat <= 0){

            Game.cardLayout.show(Game.main_panel, Game.modeGameOver);
            GameManager.running = false;
        }
        else{
            pv = pv - degat;
            System.out.println("Gold : " + gold + ", HP : " + pv);

        }
    }

    public void affichageMaison(Graphics2D graphics2D) {
        graphics2D.drawImage(image,hixtbox.x,hixtbox.y,null);

    }


    public static boolean assezArgent(int achat){
        if(!(gold - achat < 0)){
            return true;
        }else{
            return false;
        }
    }

}
