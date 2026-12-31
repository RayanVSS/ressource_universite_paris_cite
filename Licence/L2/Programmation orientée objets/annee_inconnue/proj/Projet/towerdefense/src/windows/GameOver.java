package windows;

import config.ennemies.Ennemie;
import main.Game;
import main.GameManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameOver extends JPanel {

    JLabel titleText = new JLabel("Game Over, You lose!");
    JPanel container = new JPanel();
    JButton returnButton = new JButton();
    public GameOver(GameManager gameManager){
        super();

        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));


        titleText.setFont(titleText.getFont().deriveFont(30));
        titleText.setForeground(Color.red);
        container.add(titleText);


        returnButton.setText("return to main menu");
        container.add(returnButton);

        this.add(container);

        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameManager.reset();
            }
        });

    }
}
