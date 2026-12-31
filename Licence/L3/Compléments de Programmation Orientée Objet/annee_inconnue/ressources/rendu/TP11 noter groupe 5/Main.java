package course;

import java.util.Scanner;

public class Main {

  public static void main(String[] args) throws InterruptedException {
    var piste = new Piste(4);
    Thread pisteThread = new Thread(piste);
    pisteThread.start();
    try (var scanner = new Scanner(System.in)) {
      int nbCoureur = 0;
      while (true) {
        System.out.println("Appuyez sur une touche pour ajouter un coureur.");
        scanner.nextLine();
        Thread coureurThread = new Thread(new Coureur("Coureur " + nbCoureur, piste));
        coureurThread.start();
        nbCoureur++;
      }
    }
  }
}
