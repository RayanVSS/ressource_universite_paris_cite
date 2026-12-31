package main;

import windows.GameOver;
import windows.StartMenu;
import windows.Win;

import javax.swing.*;
import java.awt.*;

public class Game extends JFrame {
    //La classe principale qui affiche le jeu

    public static  JFrame window = new JFrame();

    public static  JPanel main_panel = new JPanel();
    public static GameManager gameManager = new GameManager();

    public static CardLayout cardLayout = new CardLayout();
    public static JPanel gameOver = new GameOver(gameManager);
    public static JPanel win = new Win(gameManager);

    public static final String modeMenu = "MENU";
    public static final String modeJeu = "JEU";
    public static final String modeGameOver = "GAMEOVER";
    public static final String modeWin = "WIN";
    private JPanel mainMenu = StartMenu.getPanel();




    public Game() {
        window.setDefaultCloseOperation(EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("TOWER DEFENSE");
        window.add(main_panel);
        main_panel.setLayout(cardLayout);


        main_panel.add(gameManager, modeJeu);

        main_panel.add(gameOver, modeGameOver);
        main_panel.add(win, modeWin);

        main_panel.add(mainMenu, modeMenu);


        cardLayout.show(main_panel, modeMenu);

        window.setVisible(true);
        window.pack();


    }


    public static void main(String[] args) {
        Game game = new Game();
    }
}