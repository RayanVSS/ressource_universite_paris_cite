package course;

public class Course {

  private final String name;
  private int cpt; // remarque quand la course est lancée, on doit avoir cpt == 0
  private final int nbParticipants;
  private boolean enCours;

  public Course(String name, int nbParticipants) {
    this.name = name;
    this.nbParticipants = nbParticipants;
    this.cpt = nbParticipants;
    this.enCours = false;
  }

  @Override
  public synchronized String toString() {
    return name;
  }

  /**
   * réserver une place dans la course et attendre que tout le monde soit là pour démarrer la course
   * @return true si succès, false si échec (pas de place dans la course)
   * */
  public synchronized boolean attendDebut() throws InterruptedException {
    if (enCours) return false;
    if (cpt <= 0) return false; // Vérification supplémentaire pour éviter les inscriptions excessives
    cpt--;
    if (cpt == 0) {
      enCours = true;
      notifyAll(); // Notifier tous les coureurs que la course peut commencer
    } else {
      while (!enCours) {
        wait();
      }
    }
    return true;
  }

  /**
   * signaler avoir terminé la course et attendre les autres concurrents
   */
  public synchronized void attendFin() throws InterruptedException {
    cpt++;
    if (cpt == nbParticipants) {
      enCours = false;
      notifyAll(); // Notifier que la course est terminée
    } else {
      while (enCours) {
        wait();
      }
    }
  }
}
