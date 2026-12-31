import java.io.IOException;

public class Display {

  // Écrire vos fonctions ici

  public static void main(String[] args) {

    // Écrire vos tests ici

  }

  // Fonction pour lire une image depuis un fichier
  public static int[][] getGray(String filename) {
    try {
      Picture p = new Picture(filename);
      return p.getGray();
    } catch (IOException e) {
      System.out.println("Erreur lors de la lecture du fichier" + e.getMessage());
      return null;
    }
  }

  // Fonction pour afficher une image dans une nouvelle fenêtre
  public static void drawGray(int[][] img) {
    Picture p = new Picture(img);
    p.draw();
  }

  // Fonction pour sauvegarder une image dans un fichier
  public static void saveGray(int[][] img, String filename) {
    try {
      Picture p = new Picture(img);
      p.save(filename);
    } catch (IOException e) {
      System.out.println("Erreur lors de la sauvegarde du fichier" + e.getMessage());
    }
  }

}
