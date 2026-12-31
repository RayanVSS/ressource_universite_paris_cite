package course;

public class Piste implements Runnable {

  private Course course;

  public Piste(int nbCoureurs) {
    course = new Course("Course", nbCoureurs + 1);
  }

  /**
   * retourne la course à laquelle le joueur suivant doit s'inscrire
   */
  public Course inscription() {
    return course;
  }

  public void run() {
    while (true) {
      System.out.println("Piste prête.");
      try {
        course.attendDebut();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
      System.out.println(course + " démarrée");
      try {
        course.attendFin();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
      System.out.println(course + " terminée");
    }
  }
}
