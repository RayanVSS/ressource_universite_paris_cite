import java.util.*;

public class Synch {

    static final int nbthreads = 1000;
    private static int nb = 0;

    public static void main(String[] arg) throws Exception {
	Thread[] mesthreads = new Thread[nbthreads];
	for (int i=0; i<mesthreads.length; i++) {
	    mesthreads[i] = new Thread(new MonRun());
	    mesthreads[i].start();
	}
	for (int i=0; i<mesthreads.length; i++) {
	    mesthreads[i].join();
	}
	System.out.println(nb);
    }

    //    public static void incremente() {
    public static synchronized void incremente() {
	int c = nb;
	try { Thread.sleep(1); } catch (Exception e) { System.exit(0); }
	nb = c+1;
    }

}

class MonRun implements Runnable {
    public void run() {
	Synch.incremente();
    }
}
