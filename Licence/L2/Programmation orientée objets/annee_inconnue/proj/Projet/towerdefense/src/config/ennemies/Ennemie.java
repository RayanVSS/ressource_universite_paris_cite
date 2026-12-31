package config.ennemies;

import config.personnage.Maison;
import main.Game;
import main.GameManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Ennemie {
    //La classe principale des ennemies

    private GameManager gameManager;
    public int x,y; //les coordonnées
    public int vitesse;
    public BufferedImage[] ennemiesImage = new BufferedImage[8]; // haut1,haut2,bas1,bas2,gauche1,gauche2,droite1,droite2
    public String direction;
    public int spriteNum = 1; // sprite 1 ou 2
    private Rectangle corp = new Rectangle(x,y,GameManager.tileSize, GameManager.tileSize); //Son corp sur la map (le fait qu'il est une hitbox)
    public int pointDeVie;
    protected int degat;
    protected int goldLache;
    public static int nombreEnnemie = 0;


    public void spawnMap1(){
        Random random = new Random();
        int position = random.nextInt(2);

        if(position == 0){
            this.x = 25 * GameManager.tileSize;
            this.y = 0 * GameManager.tileSize;
            this.direction = "down";
        }
        if(position == 1){
            this.x = 0 * GameManager.tileSize;
            this.y = 25* GameManager.tileSize;
            this.direction = "right";
        }

    }

    public void spawnMap2(){
        Random random = new Random();
        int position = random.nextInt(3);

        if(position == 0){
            this.x = 27 * GameManager.tileSize;
            this.y = 6 * GameManager.tileSize;
            this.direction = "left";
        }
        if(position == 1){
            this.x = 0 * GameManager.tileSize;
            this.y = 12 * GameManager.tileSize ;
            this.direction = "right";

        }
        if(position == 2){
            this.x = 27 * GameManager.tileSize;
            this.y = 19 * GameManager.tileSize ;
            this.direction = "left";
        }


    }

    public void spawnMap3(){
        Random random = new Random();

        int position = random.nextInt(4);

        if(position == 0){
            this.x = 0* GameManager.tileSize;
            this.y = 13* GameManager.tileSize;
            this.direction = "right";
        }
        if( position== 1){
            this.x = 13* GameManager.tileSize;
            this.y = 26* GameManager.tileSize;
            this.direction = "up";

        }
        if(position == 2){
            this.x = 13* GameManager.tileSize;
            this.y = 0*GameManager.tileSize ;
            this.direction = "down";

        }
        if(position== 3){
            this.x = 26* GameManager.tileSize;
            this.y = 13* GameManager.tileSize;
            this.direction = "left";

        }
    }

    public Ennemie(){

        if(GameManager.carte == 1){
            spawnMap1();
        }
        if(GameManager.carte == 2){
            spawnMap2();
        }
        if(GameManager.carte == 3){
            spawnMap3();
        }


    }


    public void getEnnemieImage(String nomEnnemie) {

        try{
            ennemiesImage[0] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Up1.png"));
            ennemiesImage[1] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Up2.png"));

            ennemiesImage[2] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Down1.png"));
            ennemiesImage[3] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Down2.png"));

            ennemiesImage[4] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Left1.png"));
            ennemiesImage[5] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Left2.png"));

            ennemiesImage[6] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Right1.png"));
            ennemiesImage[7] = ImageIO.read(getClass().getResourceAsStream("/" + nomEnnemie + "/" + nomEnnemie + "Right2.png"));

        }catch(IOException e){

        }


    }



    public void draw (Graphics2D graphics2D){

        BufferedImage image = null;

        switch (direction){
            case "up" :
                if(spriteNum < 60){
                    image = ennemiesImage[(spriteNum/30)];
                    spriteNum++;
                }
                else{
                    spriteNum = 0;
                }
                break;


            case "down" :
                if(spriteNum < 60){
                    image = ennemiesImage[(spriteNum/30) + 2];
                    spriteNum++;
                }
                else{
                    spriteNum = 2;
                }
                break;

            case "left" :
                if(spriteNum < 60){
                    image = ennemiesImage[(spriteNum/30) + 4];
                    spriteNum++;
                }
                else{
                    spriteNum = 4;
                }
                break;

            case "right" :
                if(spriteNum < 60){
                    image = ennemiesImage[(spriteNum/30) + 6];
                    spriteNum++;
                }
                  else{
                        spriteNum = 6;
                    }
                    break;
        }

        graphics2D.drawImage(image,x,y,gameManager.tileSize,gameManager.tileSize,null);

    }


    public void deplacement(){

        if(direction == "up"){
            y = y - vitesse;
        }
        if(direction == "down"){
            y = y + vitesse;
        }
        if(direction == "left"){
            x = x - vitesse;
        }
        if(direction == "right"){
            x = x + vitesse;
        }
        corp.x = x;
        corp.y = y;

    }
    public void degatRecu(int degatTour){
        this.pointDeVie = this.pointDeVie - degatTour;
    }

    public boolean verifDansBase(){
        if(GameManager.carte == 1){
            if(this.x<= GameManager.tileSize * 27 && this.x >= GameManager.tileSize *25
                    && this.y <= GameManager.tileSize *27 && this.y >= GameManager.tileSize * 25){
                degatRecu(this.pointDeVie);
                Maison.degatRecu(this.degat);
               return true;
            }

        }

        if(GameManager.carte == 2){
            if(this.x<= GameManager.tileSize * 1 && this.x >= GameManager.tileSize *-1
                    && this.y <= GameManager.tileSize *7 && this.y >= GameManager.tileSize * 5) {
                degatRecu(this.pointDeVie);
                Maison.degatRecu(this.degat);
                return true;

            }
            if(this.x<= GameManager.tileSize * 27 && this.x >= GameManager.tileSize *25
                    && this.y <= GameManager.tileSize *14 && this.y >= GameManager.tileSize * 12) {
                degatRecu(this.pointDeVie);
                Maison.degatRecu(this.degat);
                return true;
            }
            if(this.x<= GameManager.tileSize * 1 && this.x >= GameManager.tileSize *-1
                    && this.y <= GameManager.tileSize * 21 && this.y >= GameManager.tileSize * 19){
                degatRecu(this.pointDeVie);
                Maison.degatRecu(this.degat);
                return true;
            }

        }
        if(GameManager.carte == 3){
            if(this.x<= GameManager.tileSize * 15 && this.x >= GameManager.tileSize *13
                    && this.y <= GameManager.tileSize * 15 && this.y >= GameManager.tileSize * 13){
                degatRecu(this.pointDeVie);
                Maison.degatRecu(this.degat);
                return true;
            }
        }
        return false;

    }
    public void update(){

        deplacement();

    }



    public static Ennemie randomEnnemie(){
        Random random = new Random();
        int num = random.nextInt(3);
        switch (num){
            case 0 : return new Cyclop();

            case 1 :return new Slime();

            case 2: return new Marabou();

            default: return new Slime();
        }

    }


    public static void spawnEnnemie(ArrayList<Ennemie> listEnnemie){
        nombreEnnemie = nombreEnnemie + 1;
        for(int i = 0; i < nombreEnnemie; i++){
            listEnnemie.add(randomEnnemie());
            }

    }


}
