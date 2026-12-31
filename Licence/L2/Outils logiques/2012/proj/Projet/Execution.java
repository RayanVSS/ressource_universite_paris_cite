import java.io.*;
import java.util.*;
public class Execution {

     /**
	 * Execute un programme avec des parametres
	 * @param commands un tableau avec le nom du programme et les parametres
	 */

    public static void exec(String [] commands ) {
	try {
	    String cons;
	    Process p = Runtime.getRuntime().exec(commands);
	    Scanner s = new Scanner(p.getInputStream());
	    while (s.hasNextLine()) {
		    System.out.println(s.nextLine());
	    }
	} catch (IOException e) {
	    System.err.println("Erreur d'entree sortie " + e);
	}
    }
}
