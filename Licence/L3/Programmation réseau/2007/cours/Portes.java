import java.io.*;

class Evenement {
    boolean b = true;
    public synchronized void declenche() {
        // débloque les threads qui attendent cet événement:
	notify(); 
        b = true;
    }
    public synchronized void attente() {
        while (!b) { // wait peut être interrompu par un interrupt() 
                     //alors que l'événement n'a pas eu lieu
            try {
                wait(); // bloque jusqu'à un notify()
                // obj.wait et obj.notify doivent être synchronisés 
                // sur le verrou de obj !
                // wait relache le verrou !
            }
            catch(InterruptedException e) {};
        }
        b = false;
    }
}

class Bonhomme implements Runnable {
    public void run() {
	Portes.portesouvertes[0].attente();
	Portes.deplace(0,1);
	Portes.portesouvertes[1].attente();
	Portes.deplace(1,2);
	Portes.portesouvertes[2].attente();
	Portes.deplace(2,3);
    }
}

class Clavier implements Runnable {
    public void run() {
	BufferedReader entreeClavier = 
	    new BufferedReader(new InputStreamReader(System.in));
	String saisie = "";
	try {saisie = entreeClavier.readLine();} catch (Exception e) {}
	while (saisie.compareToIgnoreCase("q") != 0) {
	    if (saisie.compareToIgnoreCase("1") == 0) {
		Portes.portesouvertes[0].declenche() ; }
	    else
	    if (saisie.compareToIgnoreCase("2") == 0) {
		Portes.portesouvertes[1].declenche() ; }
	    else
	    if (saisie.compareToIgnoreCase("3") == 0) {
		Portes.portesouvertes[2].declenche() ; }
	    else
		System.out.println("??"+saisie+"??");
	    try {saisie = entreeClavier.readLine();} catch (Exception e) {}
	}
	System.exit(0);
    }
}

class Affiche implements Runnable {
    public void run() {
	while (true) {
	    Portes.affiche();
	    try {Thread.sleep(1000);} catch (Exception e) {}
	}
    }
}

public class Portes {
    public static Evenement[] portesouvertes = new Evenement[3];
    private static int[] tableau = new int[4];
    public synchronized static void deplace(int from, int to) {
	tableau[from]--;
	tableau[to]++;
    }
    public static void affiche() {
	System.out.println(tableau[0]+"|"+tableau[1]+"|"+tableau[2]+"|"+tableau[3]);
    }
    public static void main(String[] arg) {
	portesouvertes[0] = new Evenement();
	portesouvertes[1] = new Evenement();
	portesouvertes[2] = new Evenement();
	Thread b1 = new Thread(new Bonhomme());
	Thread b2 = new Thread(new Bonhomme());
	Thread b3 = new Thread(new Bonhomme());
	Thread clavier = new Thread(new Clavier());
	Thread affiche = new Thread(new Affiche());
	tableau[0] = 3;
	b1.start();
	b2.start();
	b3.start();
	clavier.start();
	affiche.start();
    }
}
