package config.defense;

import config.ennemies.Ennemie;
import config.personnage.PersonnageControle;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.ArrayList;

public class Bombe extends Defense{
    public Bombe() {

        super(8);
        degat = 25;
        cout = 10;
        atkcooldownmax = 25;


        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Defense/Bombe.png"));

        }catch(IOException e){
            e.printStackTrace();
        }

    }

    @Override
    public void damageEnnemis(ArrayList<Ennemie> ennemis)
    {
        if(atkcooldown >= atkcooldownmax)
        {
            for (Ennemie ennemie : ennemis)
            {
                if (inRange(ennemie))
                {
                    ennemie.degatRecu(degat);
                }
            }
            atkcooldown = 0;
        }
        else
        {
            atkcooldown++;
        }
    }
}
