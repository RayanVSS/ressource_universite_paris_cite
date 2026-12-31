package config.items;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Champignon extends Item{

    public Champignon() {
        position();

        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Argent/Champignon.png"));

        }catch(IOException e){
            e.printStackTrace();
        }

    }


}
