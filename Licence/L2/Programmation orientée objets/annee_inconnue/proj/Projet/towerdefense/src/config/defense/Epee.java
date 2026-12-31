package config.defense;

import config.personnage.PersonnageControle;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Epee extends Defense{
    public Epee() {
        super(10);
        degat = 20;
        cout = 2;
        atkcooldownmax = 15;


        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Defense/Epee.png"));

        }catch(IOException e){
            e.printStackTrace();
        }

    }

}
