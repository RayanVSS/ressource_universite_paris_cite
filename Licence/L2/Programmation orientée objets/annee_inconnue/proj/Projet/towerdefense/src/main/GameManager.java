package main;

import Tiles.TilesManager;
import config.defense.Defense;
import config.ennemies.Ennemie;
import config.items.Item;
import config.personnage.Maison;
import config.personnage.PersonnageControle;
import inputs.KeyboardController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.util.ArrayList;

public class GameManager extends JPanel implements Runnable {

    //La classe qui s'occupe d'afficher le contenu du jeu


    /*       ATTRIBUTS            */

    //La taille des elements

    public static final int originalTileSize = 12; //Les tiles font 12x12
    private static final int scale = 2;
    public static final int tileSize = originalTileSize * scale; // 36x36 la taille des tile
    public static final int colonneMapMax = 27;
    public static final int ligneMapMax = 27;
    public static  int screenWidth = tileSize * colonneMapMax; // 720 pixels
    public static final int screenHeigth = tileSize * ligneMapMax; // 720 pixels

    // FPS
    private final int FPS = 60; //avoir environ 60 images par seconde
    private final double affichageInterval = 2000000000/FPS; // on a 0.016666 secondes
    private double delta = 0;
    private long lastTime = System.nanoTime();
    private long curentTime;
    private long timer = 0;

    //Les Inputs
    private  KeyListener keyListener ;
    ;

    //Entités
    private Maison maison ;
    private PersonnageControle personnageControle ;
    public  ArrayList<Ennemie> listEnnemie;
    public  ArrayList<Item> listItem;
    public  ArrayList<Defense> listDefense ;

    //Parametre
    public static int carte;
    public static TilesManager tilesManager;
    private  AssetSetter assetSetter;
    private Thread gameThread;
    public static boolean running = false;

    public static int niveau = 1;
    public static int niveauMax = 0;

    /*       Getter Setter            */
    public int getScreenWidth() {
        return screenWidth;
    }

    public int getScreenHeigth() {
        return screenHeigth;
    }


    /*       CONSTRUCTEURS           */

    public GameManager()  {
        //Le constructeur du jeu
            setPreferredSize(new Dimension(screenWidth, screenHeigth));

        //Ajout des touches du clavier
            this.setFocusable(true);
            //initialisation des attributs
            make();



    }

    /*       FONCTIONS            */



    public void make(){
        keyListener= new KeyboardController();
        addKeyListener(keyListener);
        maison= new Maison();
        personnageControle= new PersonnageControle();
        listEnnemie= new ArrayList<>();
        listItem = new ArrayList<>();
        listDefense= new ArrayList<>();
        assetSetter  = new AssetSetter(this);


    }




    public void startThread(){
        gameThread = new Thread(this);
        gameThread.start();

    }

    public void winCondition(){
        if(niveau == niveauMax){
            Game.cardLayout.show(Game.main_panel, Game.modeWin);

        }
    }

    public void reset(){
        listEnnemie.clear();
        listDefense.clear();
        listItem.clear();
        niveau =1;
        Ennemie.nombreEnnemie = 0;
        Game.cardLayout.show(Game.main_panel, Game.modeMenu);

    }

    public void update () {
        //if we finish the normal mode
        winCondition();

        //personnage
        personnageControle.deplacement();

        //ennemie
        for(int i = 0; i< listEnnemie.size(); i++){
            if(listEnnemie.get(i) != null){
                listEnnemie.get(i).update();
            }
        }

        //item
        assetSetter.addItem();
        Item.updateItem(personnageControle, listItem);

        //defense
        Defense.ajoutTour(personnageControle, listDefense);



        for(Defense defense : listDefense){
            defense.updateDefense(listEnnemie);
        }

        ArrayList<Ennemie> deleteEnemie = new ArrayList<>();
          for(Ennemie ennemie : listEnnemie)
        {
            if(ennemie.pointDeVie <= 0 || ennemie.verifDansBase()){
                deleteEnemie.add(ennemie);
            }
        }

        listEnnemie.removeAll(deleteEnemie);
    }



    public void paintComponent (Graphics g){

        super.paintComponent(g);
        Graphics2D graphics2D = (Graphics2D) g;

        //Map
        tilesManager.draw(graphics2D);


        //Maison
        maison.affichageMaison(graphics2D);

        //Personnage
        personnageControle.affichage(graphics2D);

        //Ennemie

        for (int i = 0; i < listEnnemie.size(); i++) {
                listEnnemie.get(i).draw(graphics2D);
            }

        if(listEnnemie.size() <= 0){
            niveau ++;
            Ennemie.spawnEnnemie(listEnnemie);
        }

        //Item
        for(int y = 0; y< listItem.size();y++){
                listItem.get(y).drawItem(graphics2D);
        }

        //Defense
        for(int z = 0; z< listDefense.size();z++){
            listDefense.get(z).drawDefense(graphics2D);
        }





    }


    public void gameLoop(){

            //Met a jour les deplacements des monstres et les informations sur l'ecran
            while (gameThread != null && running) {


                curentTime = System.nanoTime();
                delta += (curentTime - lastTime) / affichageInterval;
                timer += curentTime - lastTime;
                lastTime = curentTime;

                if(delta >= 1){

                    update();
                    repaint();


                    delta--;
                }

                if(timer >= 1000000000){
                    timer = 0;
                }



            }

    }

    @Override
    public void run(){

    gameLoop();



    }



}

