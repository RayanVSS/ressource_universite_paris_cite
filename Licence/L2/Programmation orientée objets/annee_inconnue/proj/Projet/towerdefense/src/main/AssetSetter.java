package main;

import config.ennemies.Slime;
import config.items.Arbre;
import config.items.ArbreNeige;
import config.items.Champignon;
import config.items.Item;

import java.util.Random;

public class AssetSetter {

    GameManager gameManager;
    Item item;

    public AssetSetter(GameManager gm){
        this.gameManager = gm;
    }



    public void setItem(){

        if(GameManager.carte == 1){
            ArbreNeige AN = new ArbreNeige();
            AN.position();
            gameManager.listItem.add(AN);

        }
        if(GameManager.carte == 2){
            Champignon C = new Champignon();
            C.position();
            gameManager.listItem.add(C);
        }
        if(GameManager.carte == 3){
            Arbre A = new Arbre();
            A.position();
            gameManager.listItem.add(A);

        }



    }



    public void addItem(){

        if(Item.nombreMax != gameManager.listItem.size()){

            if(Item.tempSpawn <= Item.compteurSpawn   ){

                setItem();
                Item.compteurSpawn = 0;

            }
            else{

                Item.compteurSpawn++;

            }

        }

    }


}
