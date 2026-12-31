import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FichierTexte test = new FichierTexte("ABCD");
        test.afficher();
        test.editer(new Scanner(System.in),true);
        test.afficher();



    }
}