import java.io.*;
import java.util.*;

class Pendu {

    public static void main(String[] args) {
        /* Pioche un mot au hasard dans le dictionnaire et l'affiche */
        int x = randRange(0, dictSize);
        String w = wordFromDict(x);
        System.out.println(w);
    }

    /**** Les fonctions auxiliaires ****/

    /*
     * Fonctions fournies pour cet exercice afin de charger le dictionnaire
     * "dico_fr.txt" puis de renvoyer le mot numéro i dans ce dictionnaire.
     */

    static String dictName = "dico_fr.txt";
    static int dictSize = 336531;
    static String[] dict = new String[dictSize];
    static boolean dictLoaded = false;

    public static void loadError() {
        System.out.println("Erreur de chargement du fichier texte !");
        System.exit(1);
    }

    public static void loadDict() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(dictName));
            for (int i = 0; i < dictSize; i++) {
                dict[i] = br.readLine();
                if (dict[i] == null) {
                    loadError();
                }
            }
            dictLoaded = true;
            br.close();
        } catch (Exception e) {
            loadError();
        }
    }

    public static String wordFromDict(int i) {
        if (!dictLoaded) {
            loadDict();
        }
        return dict[i];
    }

    /*
     * Fonction fournie pour cet exercice qui renvoie au hasard un entier
     * entre a (inclus) et b (exclus)
     */

    static Random rand = new Random();

    public static int randRange(int a, int b) {
        return (rand.nextInt(b - a) + a);
    }

}
