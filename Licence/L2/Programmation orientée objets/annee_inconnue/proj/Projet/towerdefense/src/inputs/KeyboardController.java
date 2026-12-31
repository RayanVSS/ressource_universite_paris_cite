package inputs;

import config.defense.Defense;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.security.Key;

public class KeyboardController implements KeyListener {
    //La classe qui s'occupe du clavier

    public static boolean haut = false;
    public static boolean bas = false;
    public static boolean droite = false;
    public static boolean gauche = false;


    public static boolean epee = false;
    public static boolean arc = false;
    public static boolean bombe = false;



    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int entier = e.getKeyCode();
        if(entier == KeyEvent.VK_UP){
            haut = true;
        }
        if(entier == KeyEvent.VK_DOWN){
            bas = true;
        }
        if(entier == KeyEvent.VK_LEFT){
            gauche = true;
        }
        if(entier == KeyEvent.VK_RIGHT){
            droite = true;
        }

        if(entier == KeyEvent.VK_A){
            epee = true;
        }
        if(entier == KeyEvent.VK_Z){
            arc = true;
        }
        if(entier == KeyEvent.VK_E){
            bombe = true;
        }





    }

    @Override
    public void keyReleased(KeyEvent e) {
        int entier = e.getKeyCode();
        if(entier == KeyEvent.VK_UP){
            haut = false;
        }
        if(entier == KeyEvent.VK_DOWN){
            bas = false;
        }
        if(entier == KeyEvent.VK_LEFT){
            gauche = false;
        }
        if(entier == KeyEvent.VK_RIGHT){
            droite = false;
        }


        if(entier == KeyEvent.VK_A){
            epee = false;
        }
        if(entier == KeyEvent.VK_Z){
            arc = false;
        }
        if(entier == KeyEvent.VK_E){
            bombe = false;
        }


    }
}
