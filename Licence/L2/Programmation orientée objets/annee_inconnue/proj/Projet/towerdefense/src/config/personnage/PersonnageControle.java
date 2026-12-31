package config.personnage;

import config.items.Item;
import inputs.KeyboardController;
import main.GameManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class PersonnageControle {
    public  int x ;
    public  int y ;
    public Rectangle hitbox = new Rectangle(x,y,GameManager.tileSize ,GameManager.tileSize);
    private int vitesse = 5;
    private BufferedImage[] imagePersonnage = new BufferedImage[2];
    private int spriteNum = 1; // 1 ou 2


    public void getPersonnageimage()  {
        try{

            imagePersonnage[0] = ImageIO.read(getClass().getResourceAsStream("/Personnage/Personnage1.png"));
            imagePersonnage[1] = ImageIO.read(getClass().getResourceAsStream("/Personnage/Personnage2.png"));

        }catch (Exception e){
            e.printStackTrace();
        }



    }


   public PersonnageControle() {
       getPersonnageimage();

        x = 13*GameManager.tileSize;
        y = 13*GameManager.tileSize;
        getPersonnageimage();

   }


   public void deplacement(){
       if(KeyboardController.haut){
           y -= vitesse;
           hitbox.y = y;
       }
        if(KeyboardController.bas){
           y += vitesse;
           hitbox.y = y;
       }
        if(KeyboardController.gauche){
           x -= vitesse;
           hitbox.x = x;
       }
        if(KeyboardController.droite){
           x += vitesse;
           hitbox.x =x;
       }


   }

   public void affichage(Graphics2D graphics2D){

        BufferedImage bufferedImage = null;
        if(spriteNum == 1){
            bufferedImage = imagePersonnage[1];
            spriteNum ++;
        }
        if(spriteNum == 2){
            bufferedImage = imagePersonnage[0];
            spriteNum --;
        }

        graphics2D.drawImage(bufferedImage,x,y,null);

   }








}
