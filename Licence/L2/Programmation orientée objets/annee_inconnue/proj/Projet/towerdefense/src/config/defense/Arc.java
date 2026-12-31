package config.defense;

import config.personnage.PersonnageControle;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Arc extends Defense{

    public Arc() {
        super(15);
        degat = 15;
        cout = 5;
        atkcooldownmax = 20;


        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Defense/Arc.png"));

        }catch(IOException e){
            e.printStackTrace();
        }

    }
}
