import java.util.*;
import java.io.*;

public class Labyrinthe{

    public static int[][] labyrinth;
    public static int playerRow = 0;
    public static int playerCol = 0;
    public static int playerDir = 1; // 0: haut, 1: droite, 2: bas, 3: gauche.
        
    // Cette fonction prend en argument le nom d'un fichier
    // contenant la description d'un labyrinthe
    // et renvoie la liste de liste d'entiers correspondante
    public static int[][] loadLabyrinth(String fileName){
        int[][]labyrinth={};
        try{
            Scanner sc=new Scanner(new File(fileName)).useDelimiter("\n");
            int c=0;
            //On compte le nombre de lignes
            while(sc.hasNext()){
                c=c+1;
                String tmp=sc.next();
            }
            labyrinth=new int[c][];
            sc=new Scanner(new File(fileName)).useDelimiter("\n");
            int i=0;
            while(sc.hasNext()){
                String ligne=sc.next();
                String[] splitLine=ligne.split(",");
                labyrinth[i]=new int[splitLine.length];
                for(int j=0;j<splitLine.length;j=j+1){
                    labyrinth[i][j]=Integer.parseInt(splitLine[j]);
                }
                i=i+1;
            }
            
        }
        catch(Exception e){
            System.out.println("Probleme dans la lecture du fichier "+fileName);
            e.printStackTrace();
        }
        return labyrinth;
    }

    // Cette fonction efface le contenu du terminal et place le curseur en haut à gauche
    private static void clearScreen() {
        System.out.print("\033[H\033[2J"); // ANSI escape code to clear the screen
        System.out.println();
    }

    // Cette fonction affiche l'état actuel du labyrinthe, puis attend 200 milisecondes.
    // Le joueur est représenté par un triangle bleu, l'arrivée par une étoile jaune.
    public static void draw() {
        clearScreen();
        for (int i=0; i<labyrinth.length; i++) {
            for (int j=0; j<labyrinth[0].length; j++) {
                if (i == playerRow && j == playerCol) {
                    System.out.print("\u001B[36m"); // Set color to cyan
                    switch (playerDir) {
                    case 0:
                        System.out.print("▲");
                        break;
                    case 1:
                        System.out.print("▶");
                        break;
                    case 2:
                        System.out.print("▼");
                        break;
                    case 3:
                        System.out.print("◀");
                        break;                        
                    }
                    System.out.print("\u001B[0m"); // Reset color
                } else if (i == labyrinth.length-1 && j == labyrinth[0].length-1) {
                    System.out.print("\u001B[33m★\u001B[0m");
                } else {
                    System.out.print(labyrinth[i][j] == 0 ? '▒' : " ");
                }
            }
            System.out.println();
        }
        System.out.println();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
  
    public static void turnLeft() {
        // TODO: Questions 1 et 2

        draw(); // Re-dessine le labyrinthe après déplacement du joueur.
    }

    public static void goForward() {
        // TODO: Question 5
        
        draw(); // Re-dessine le labyrinthe après déplacement du joueur.
    }
    
    public static void main(String[] args){
        labyrinth = loadLabyrinth("labyrinthe1.csv");
        draw();
    }

}
