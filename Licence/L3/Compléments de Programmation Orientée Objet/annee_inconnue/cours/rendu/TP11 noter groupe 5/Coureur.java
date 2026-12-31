package course;

import static course.Util.sleepRandom;

public class Coureur implements Runnable {

  private final Piste piste;
  private final String name;

  public Coureur(String name, Piste piste) {
    this.name = name;
    this.piste = piste;
  }

  /**
   * Simuler la course de ce coureur
   * @throws InterruptedException
   */
  public void courir() throws InterruptedException {
    sleepRandom();
  }

  @Override
  public void run() {
    try {
      Course course = piste.inscription();
      if (course.attendDebut()) {
        System.err.println(
          name + ": commence à courir dans la course " + course
        );
        courir();
        System.err.println(name + ": finit de courir dans la course " + course);
        course.attendFin();
      } else {
        System.err.println("Il n'y a plus de place dans la course");
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
