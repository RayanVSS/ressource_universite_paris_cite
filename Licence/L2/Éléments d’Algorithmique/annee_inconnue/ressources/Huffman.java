
public class Huffman {

    // Les arbres binaires pour representer les codes...

    static abstract class Arbre {
	void affiche() {
	    afficheCode("");
	}
	abstract void afficheCode(String s);
	abstract void CompleterRacine(Arbre r);
	abstract String Decoder(String m,int i);
    }

    static class Noeud extends Arbre {
	public Arbre fg, fd;
	Noeud(Arbre g, Arbre d) {fg=g; fd=d;}
	void afficheCode(String s) {
	    fg.afficheCode(s+"0");
	    fd.afficheCode(s+"1");
	}
	void CompleterRacine(Arbre r) {
	    fg.CompleterRacine(r); 
	    fd.CompleterRacine(r); 
	}
	String Decoder(String m,int i) {
	    if (i>= m.length()) return "";
	    if (m.charAt(i) == '0') 
		return fg.Decoder(m,i+1);
	    else return fd.Decoder(m,i+1);
	}

    }

    static class Feuille extends Arbre {
	public char lettre;
	public Arbre racine;
	Feuille(char c) {lettre=c;racine=null;}
	void afficheCode(String s) {
	    System.out.println(lettre+" -> "+s);
	}
	void CompleterRacine(Arbre r) {
	    racine = r; 
	}
	String Decoder(String m,int i) {
	    return lettre+racine.Decoder(m,i);
	}

    }


    // Paire arbre,freq
    static class PaireFA {
	public int freq;
	public Arbre a;
	PaireFA(int f, Arbre arb) {freq=f;a=arb;}
    }


    // Liste chainee triee selon freq
    static class LCT {
	static class Cell {
	    PaireFA paire;
	    Cell suiv;
	    Cell(int f, Arbre arb,Cell s) {paire = new PaireFA(f,arb); suiv = s;}
	}
    
	Cell premier;
	int taille;

	LCT() {premier = null; taille=0;}
	void Ajouter(Arbre arb, int f) {
	    taille++;
	    if (premier == null) {
		premier = new Cell(f,arb,null);
	    }
	    else if (premier.paire.freq >= f) {
		premier = new Cell(f,arb,premier);
		return;
	    }
	    else { 
		Cell prec=null, aux = premier;
		while (aux != null && aux.paire.freq < f) {
		    prec = aux;
		    aux = aux.suiv;
		}
		prec.suiv = new Cell(f,arb,aux);
	    }
	}

	PaireFA ExtraireMin() {
	    if (premier==null) {
		System.out.println("ExtraireMin : erreur ! Liste vide !");
		return new PaireFA(0,null);
	    }
	    taille--;
	    PaireFA p = premier.paire;
	    premier = premier.suiv;
	    return p;
	}
    }  // de la classe LCT



    static Arbre CodeH(char[] A,int[] F) {
	LCT liste = new LCT();
	System.out.println("Construction des feuilles... et insertion dans la liste... ");
	for (int i=0;i<A.length;i++) 
	    liste.Ajouter(new Feuille(A[i]),F[i]);
	
	System.out.println("Construction du code... ");
	PaireFA p1, p2;
	while (liste.taille > 1) {
	    p1 = liste.ExtraireMin();
	    p2 = liste.ExtraireMin();
	    liste.Ajouter(new Noeud(p1.a,p2.a), p1.freq+p2.freq);
	}
	p1 = liste.ExtraireMin();
	// on finalise le code et faisant pointer les feuilles à la racine...
	Arbre code = p1.a; 
	code.CompleterRacine(code);
	
	return code;
    }


    static String Decoder(String m,Arbre code) {
	return code.Decoder(m,0);
    }

    public static void main(String[] args) {
	//int[] F = {45,13,12,16,9,5};
	//	char[] A = {'a', 'b', 'c', 'd', 'e', 'f'};

	int[] F = {4,13,12,16,9,5,8,19,20,11,6,9};
	char[] A = {'a', 'b', 'c', 'd', 'e', 'f','g','h','i','j','k','l'};

	Arbre Code = CodeH(A,F);
	Code.affiche();

	System.out.println("Decodage...");
	System.out.println("001011100110111110000");
	System.out.println(Decoder("001011100110111110000",Code));
	
    }

}