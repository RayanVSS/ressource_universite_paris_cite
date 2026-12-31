package config.items;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Arbre extends Item{

    public Arbre() {
        position();

        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Argent/Arbre.png"));

        }catch(IOException e){
            e.printStackTrace();
        }

    }


}
