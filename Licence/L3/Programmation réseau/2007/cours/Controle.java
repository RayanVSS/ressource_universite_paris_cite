class Affichage extends Thread {
    public boolean continuer = true;
    public void run ()
    {
        while (continuer) {
            System.out.println("paf");
            try { Thread.sleep(1000); } catch (Exception e) { System.exit(0); }
        }
        System.out.println("pof");
    }
}

class Controle {
    public static void main (String[] args) throws Exception
    {
        System.out.println("Appuyer sur return pour commencer.");
        System.in.read();

        Affichage t = new Affichage();
        t.start();

        System.out.println("Appuyer sur return pour terminer.");
        System.in.read();

        t.continuer = false;

        System.out.println("Fini.");
    }
}
