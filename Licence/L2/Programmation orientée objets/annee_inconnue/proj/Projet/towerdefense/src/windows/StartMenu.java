package windows;

import Tiles.TilesManager;
import main.Game;
import main.GameManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class StartMenu{




    public static JPanel getPanel(){

        // Création d'un JPanel pour contenir l'image de fond et le bouton
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

            }
        };

        // Layout pour centrer le bouton
        panel.setLayout(new GridBagLayout());

        JButton startButton = new JButton("Normal");
        startButton.setFont(new Font("Arial", Font.PLAIN, 40));
        startButton.setBackground(Color.GREEN);

        startButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // blinkThread.interrupt();  Arrête le clignotement
                String[] options = {"Facile", "Moyen", "Difficile"};
                int choice = JOptionPane.showOptionDialog(Game.main_panel,
                        "Choisissez le niveau de difficulté :",
                        "Niveau de difficulté",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        null);

                if (choice == 0) {
                    // Niveau facile - ouvrir l'interface de jeu existante
                    GameManager.running = true;
                    GameManager.carte = 1;
                    GameManager.niveauMax = 10;
                    GameManager.tilesManager = new TilesManager(new GameManager());
                    Game.cardLayout.show(Game.main_panel, Game.modeJeu);
                    Game.gameManager.startThread();



                } else if (choice == 1) {
                    // Générer l'interface pour le niveau moyen
                    GameManager.running = true;
                    GameManager.carte = 2;
                    GameManager.niveauMax = 20;
                    GameManager.tilesManager = new TilesManager(new GameManager());
                    Game.cardLayout.show(Game.main_panel, Game.modeJeu);
                    Game.gameManager.startThread();

                } else if (choice == 2) {
                    // Générer l'interface pour le niveau difficile
                    GameManager.running = true;
                    GameManager.carte = 3;
                    GameManager.niveauMax = 30;
                    GameManager.tilesManager = new TilesManager(new GameManager());
                    Game.cardLayout.show(Game.main_panel, Game.modeJeu);
                    Game.gameManager.startThread();


                }
            }
        });

        panel.add(startButton);
        JButton marathonButton = new JButton("Marathon");
        marathonButton.setFont(new Font("Arial", Font.PLAIN, 40));
        marathonButton.setBackground(Color.GREEN);
        marathonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GameManager.running = true;
                GameManager.carte = 3;
                GameManager.niveauMax = Integer.MAX_VALUE;
                GameManager.tilesManager = new TilesManager(new GameManager());
                Game.cardLayout.show(Game.main_panel, Game.modeJeu);
                Game.gameManager.startThread();

            }
        });
        panel.add(marathonButton);


        // Récupérer les dimensions de l'interface de jeu
        int gameScreenWidth = Game.gameManager.getScreenWidth();
        int gameScreenHeight = Game.gameManager.getScreenHeigth();

        // Définir la taille de la fenêtre d'accueil en fonction de l'interface de jeuGame.window.setSize(gameScreenWidth, gameScreenHeight);

        panel.setPreferredSize(new Dimension(gameScreenWidth, gameScreenHeight));

        return panel;
    }


}


