import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static java.awt.Color.WHITE;
import static java.awt.Color.white;

public class ImageEditModel {
    BufferedImage image;

    public BufferedImage getImage() {
        return image;
    }

    public ImageEditModel(String chemin) throws IOException {
        ImageIO.read(new File(chemin));
    }
    public void fillzone(Rectangle z, int[][] pixels){
        Graphics graphics = image.getGraphics();
        graphics.setColor(WHITE);
        graphics.fillRect(z.x,z.y,z.width,z.height);
        for(int i = 0; i< pixels.length;i++){
            for(int e = 0; e< pixels.length;e++){
                image.setRGB(i,e, pixels[i][e]);
            }
        }
    }

    public void clearzone(Rectangle z)
    {
        Color color = Color.white;
        int srgb = color.getRGB();
        int[][] tab_pix = new int[z.height][z.width];
        for(int i = 0; i < z.height; i++)
        {
            for(int j = 0; j < z.width; j++)
            {
                tab_pix[i][j] = srgb;
            }
        }

        fillzone(z, tab_pix);
    }
}
