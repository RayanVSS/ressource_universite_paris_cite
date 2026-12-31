public class Main {
    public static void main(String[] args) {
        Resource_safe sharedResource = new Resource_safe();

        Runnable updateRessource1Task = () -> {
            for (int i = 1; i <= 1000; i++) {
                sharedResource.updateRessource1(i);
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable updateRessource2Task = () -> {
            for (int i = 1; i <= 1000; i++) {
                sharedResource.updateRessource2(i);
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable readSumTask = () -> {
            for (int i = 1; i <= 1000; i++) {
                int sum = sharedResource.readResourceSum();
                System.out.println("Thread " + Thread.currentThread().getName() + " - Somme: " + sum);
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
        Thread[] threads = new Thread[10];
        for (int i = 0; i < threads.length; i++) {
            if (i % 3 == 0) {
                threads[i] = new Thread(updateRessource1Task, "Updater1-" + i);
            } else if (i % 3 == 1) {
                threads[i] = new Thread(updateRessource2Task, "Updater2-" + i);
            } else {
                threads[i] = new Thread(readSumTask, "Reader-" + i);
            }
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Le thread principal a été interrompu.");
            }
        }

        System.out.println("Toutes les opérations concurrentes sont terminées.");
    }
}
