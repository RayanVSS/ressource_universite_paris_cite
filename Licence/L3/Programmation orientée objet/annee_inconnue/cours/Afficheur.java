// Les packages d'entree-sortie
import java.io.*;

// La classe afficheur pour voir les deplacements des disques

public class Afficheur {
    // Quelques drapeaux pour connaitre les options demandees
    private boolean isTxt = true;
    private boolean isWait = false;

    // Le compteur de deplacement
    private static int cpt = 0;

    // Le lecteur tamponne pour le clavier
    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    // Le constructeur prend en argument les options demandees
    public Afficheur(String s) {
	// Analyse des options
	for (int i = 1; i < s.length(); i++)
	    switch (s.charAt(i)) {
	    case 'w': isWait = true; break; // Attendre entre chaque deplacement
	    case 'n': isTxt = false; break; // Ne pas afficher les deplacements
	    default: // Option non reconnue
		usage("option invalide -- " + s.charAt(i));
		System.exit(3);
	    }
    }

    // Affichage des piles
    public void affiche(Pile a, Pile b, Pile c, int n) {
	// On incremente le compteur de deplacement
	cpt++;

	// Si on doit afficher, on affiche
	if (isTxt) aff_txt(a,b,c,n);

	// Si on doit attendre
	if (isWait) { // On demande d'appuyer sur entree
	    System.out.println("Appuyez sur Entree...");
	    try { br.readLine(); } catch (Exception e) {}
	}
    }

    // Calcul de la taille d'une pile
    private int taille(Pile p) {
	// Si la pile est vide c'est 0
	if (p.estVide()) return 0;
	else { // Sinon, on retire un element
	    int res, aux = p.depile().getValue();
	    // On calcule la taille de la pile sans cet element
	    res = taille(p);
	    // On rempile l'element
	    p.empile(new ElementPile(aux));
	    // On renvoie la taille + 1
	    return res + 1;
	}
    }

    // Pour obtenir le nieme element d'une pile de taille t
    private int nieme(Pile p, int n, int t) {
	// Si il n'y a pas assez d'elements sur la pile, on renvoie 0
	if (n > t) return 0;
	else { // Sinon on depile un element
	    int res, aux = p.depile().getValue();
	    if (n == t) res = aux; // Si c'est celui qu'on cherche on garde celui-la
	    else res = nieme(p,n,t-1); // Sinon on recommence recursivement
	    p.empile(new ElementPile (aux)); // Puis on rempile
	    return res; // Et on renvoie la valeur
	}
    }

    // Affichage d'un disque
    private void printDisque(int n, int d) {
	for (int i = 1; i <= n-d; i++) System.out.print(" ");
	if (d == 0) System.out.print("|");
	else {
	    System.out.print("<");
	    for (int i = 1; i < d; i++) System.out.print("*");
	    System.out.print("*");
	    for (int i = 1; i < d; i++) System.out.print("*");
	    System.out.print(">");
	}
	for (int i = 1; i <= n-d; i++) System.out.print(" ");
    }

    // Affichage de l'etat du jeu
    public void aff_txt(Pile a, Pile b, Pile c, int n) {
	int ta, tb, tc;

	// On affiche trois sommets vides pour faire joli
	printDisque(n,0);
	System.out.print(" ");
	printDisque(n,0);
	System.out.print(" ");
	printDisque(n,0);
	System.out.println();

	// Puis on calcule les trois tailles des piles
	ta = taille(a);
	tb = taille(b);
	tc = taille(c);

	// On affiche ligne par ligne les piles
	for (int i = n; i >= 1; i--) {
	    printDisque(n,nieme(a,i,ta));
	    System.out.print(" ");
	    printDisque(n,nieme(b,i,tb));
	    System.out.print(" ");
	    printDisque(n,nieme(c,i,tc));
	    System.out.println();
	}

	// On affiche la base des piles pour faire joli
	for (int i = 1; i <= 6 * n + 5; i++) System.out.print("-");
	System.out.println("\n\n");
   }

    // Pour connaitre le bon usage du programme
    public static void usage(String mess) {
	System.out.println("java Afficheur : " + mess);
	System.out.println("Usage : java Afficheur [-wn] nb_disques");
	System.out.println("Options :");
	System.out.println("\t-w\tattend apres chaque deplacement");
	System.out.println("\t-n\taffiche uniquement le nombre de deplacements");
    }

    // Le main qui lance la jeu
    public static void main(String[] args) {
	Hanoi jeu;
	int n =0;
	String s = "";

	// Analyse des parametres de la ligne de commande
	try { n = Integer.parseInt(args[0]); }
	catch (ArrayIndexOutOfBoundsException e) {
	    usage("Indiquez un nombre de disques");
	    System.exit(1);
	}
	catch (NumberFormatException e) {
	    if (args[0].charAt(0) == '-') s = args[0];
	    else {
		usage("Argument invalide : " + args[0]);
		System.exit(1);
	    }
	    try { n = Integer.parseInt(args[1]); }
	    catch (ArrayIndexOutOfBoundsException e2) {
		usage("Indiquez un nombre de disques");
		System.exit(1);
	    }
	    catch (NumberFormatException e2) {
		usage("Nombre invalide : " + args[1]);
		System.exit(1);
	    }
	}

	if (n < 0) {
	    usage("Nombre negatif : " + n);
	    System.exit(1);
	}

	// Construction du jeu
	jeu = new Hanoi(n,new Afficheur(s));
	jeu.affiche();

	// Lancement du jeu
	jeu.joue();

	// Affichage du nombre de deplacements
	System.out.println("Nb de deplacements : " + --cpt);
    }
}

