package config.items;

import javax.imageio.ImageIO;
import java.io.IOException;

public class ArbreNeige extends Item{

    public ArbreNeige() {
        position();

        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Argent/ArbreNeige.png"));

        }catch(IOException e){
            e.printStackTrace();
        }

    }


}
