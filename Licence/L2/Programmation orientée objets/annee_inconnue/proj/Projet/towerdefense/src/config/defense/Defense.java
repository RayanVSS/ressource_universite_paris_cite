package config.defense;

import Tiles.TilesManager;
import config.ennemies.Ennemie;
import config.personnage.Maison;
import config.personnage.PersonnageControle;
import inputs.KeyboardController;
import main.GameManager;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Defense {

    private int x, y;
    protected BufferedImage image;
    protected int degat;
    protected static int cout;
    protected int range;
    protected int atkcooldown;
    protected int atkcooldownmax;

    protected Ennemie target;

    public Rectangle rangeAttack = new Rectangle(x,y,range*GameManager.tileSize,range*GameManager.tileSize);

    public GameManager gameManager;


    public Defense(int range){
        this.range = range;
    }

    public void updateDefense(ArrayList<Ennemie> listeEnnemie){
        damageEnnemis(listeEnnemie);
    }

    public void drawDefense(Graphics2D graphics2D) {
        graphics2D.drawImage(image,x,y,gameManager.tileSize,gameManager.tileSize,null);
        graphics2D.setColor(Color.BLUE);
        graphics2D.fill(rangeAttack);
        graphics2D.draw(rangeAttack);


    }


    public static void positionAjoutTour(Defense defense, PersonnageControle personnageControle, ArrayList<Defense> listDefense){

      if(TilesManager.mapTileNum[personnageControle.x/GameManager.tileSize][personnageControle.y/GameManager.tileSize] == 3){
            Maison.gold -= defense.cout;
            defense.x = personnageControle.x;
            defense.y = personnageControle.y;
            listDefense.add(defense);
        }



    }

    public static void ajoutTour(PersonnageControle personnageControle,ArrayList<Defense> listDefense){
        if(KeyboardController.epee){
            if(Maison.assezArgent(cout)){
                Maison.gold -= cout;
                System.out.println("Gold : " + Maison.gold + ", HP : " + Maison.pv);

                positionAjoutTour(new Epee(),personnageControle,listDefense );
            }
        }

        if(KeyboardController.arc){
            if(Maison.assezArgent(cout)){
                Maison.gold -= cout;
                System.out.println("Gold : " + Maison.gold + ", HP : " + Maison.pv);
                positionAjoutTour(new Arc(),personnageControle, listDefense);
            }
        }

        if(KeyboardController.bombe){
            if(Maison.assezArgent(cout)){
                Maison.gold -= cout;
                System.out.println("Gold : " + Maison.gold + ", HP : " + Maison.pv);
                positionAjoutTour(new Bombe(),personnageControle, listDefense);
            }
        }


    }

    protected boolean inRange(Ennemie ennemie)
    {
        return Math.sqrt(Math.pow(x - ennemie.x, 2) + Math.pow(y - ennemie.y, 2)) <= range * GameManager.tileSize;
    }

    private Ennemie getTargetsInRange(ArrayList<Ennemie> ennemis)
    {
        ArrayList<Ennemie> res = new ArrayList<>();

        for (Ennemie ennemie : ennemis)
        {
            //System.out.println(Math.sqrt(Math.pow(x - ennemie.x, 2) + Math.pow(y - ennemie.y, 2)) + " <= " +  range * GameManager.tileSize);

            if (inRange(ennemie))
            {
                res.add(ennemie);
            }
        }

        if (!res.isEmpty())
        {
            return res.get(0);
        }

        return null;
    }

    private boolean exists(ArrayList<Ennemie> ennemies){
        for(Ennemie ennemie : ennemies){
            if(target == ennemie){
                return true;
            }
        }
        return false;
    }

    public void damageEnnemis(ArrayList<Ennemie> ennemis)
    {
        //System.out.println(target);
        atkcooldown++;
        if(target == null || !inRange(target) || !(exists(ennemis)))
        {
            target = getTargetsInRange(ennemis);
        }
        if (target != null)
        {
            //System.out.println("countdown" + atkcooldown);
            if(atkcooldown >= atkcooldownmax)
            {
                //System.out.println("degat" + degat);
                target.degatRecu(degat);
                atkcooldown = 0;
            }
        }
    }
}
