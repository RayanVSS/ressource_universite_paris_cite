import java.util.Scanner;

public class Pendu {
    private String mot = "SOLID";
    private char[] lettres;
    private Scanner scanner;

    public Pendu() {
        this.lettres = new char[mot.length()];
        for (int i = 0; i < mot.length(); i++) {lettres[i] = '_';}
        this.scanner = new Scanner(System.in);
    }

    public void play() {
        boolean fini = false;
        int essais = 0; while (!fini) {
            print1(essais);
            char c = print2();
            if (!verifier_lettre(c)) {
                essais++;
                System.out.println("Mauvaise lettre!");
            }
            System.out.println("\n");
            fini = verifierFin(essais);
        }
    }

    private void print1(int essais) {
        System.out.println("Mot actuel: " + String.valueOf(lettres));
        System.out.println("Il vous reste " + (6 - essais) + " vies.");
    }

    private char print2() {
        System.out.println("Entrez une lettre:");
        return scanner.next().charAt(0);
    }

    private boolean verifier_lettre(char y) {
        boolean trouve = false;
        for (int i = 0; i < mot.length(); i++) {
            if (mot.charAt(i) == y) {
                lettres[i] = y;
                trouve = true;
            }
        }
        return trouve;
    }

    private boolean verifierFin(int essais) {
        if ((String.valueOf(lettres).equals(mot)) || (essais == 6)){
            if (String.valueOf(lettres).equals(mot)) {
                System.out.println("Bravo, vous avez trouvé le mot: " + mot);}
            if (essais == 6) {
            System.out.println("Game Over! Le mot était: " + mot);}
            return true;
        }
        else{return false;}
    }

    public static void main(String[] args) {
        Pendu pendu = new Pendu();
        pendu.play();
    }
}
