package Tiles;

import java.awt.image.BufferedImage;

public class Tile
{
//La classe des images(Tile)
public BufferedImage image;
public Tile(BufferedImage im ){
        this.image = im;
        }

public Tile() {

        }


public BufferedImage getImage() {
        return image;
        }
        }