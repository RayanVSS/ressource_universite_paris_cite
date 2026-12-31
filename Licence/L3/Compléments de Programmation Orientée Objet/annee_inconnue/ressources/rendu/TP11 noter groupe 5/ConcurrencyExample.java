package course;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConcurrencyExample {

    // Ressource partagée : compteur
    private int counter = 0;

    // Verrou pour protéger l'accès à la ressource
    private final Lock lock = new ReentrantLock();

    // Méthode synchronisée utilisant un verrou explicite
    public void incrementCounter() {
        lock.lock(); // Acquiert le verrou
        try {
            counter++;
            System.out.println(Thread.currentThread().getName() + " a incremente : " + counter);
        } finally {
            lock.unlock(); // Libère le verrou
        }
    }

    public static void main(String[] args) {
        ConcurrencyExample example = new ConcurrencyExample();

        // Définition d'une tâche pour les threads
        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                example.incrementCounter();
                try {
                    Thread.sleep(100); // Pause pour simuler une tâche plus longue
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        // Création et démarrage de threads
        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");

        thread1.start();
        thread2.start();

        try {
            thread1.join(); // Attend la fin du thread 1
            thread2.join(); // Attend la fin du thread 2
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Programme termine.");
        System.out.println("Valeur finale du compteur : " + example.counter);
    }
}
