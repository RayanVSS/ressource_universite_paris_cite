// Jeu d'alumettes peer to peer en java

// Cette version du jeu prend en paramètres :
// le nombre d'allumettes
// le nombre max d'allumettes qu'un joueur peut prendre
// mon adresse IP
// mon numéro de port
// une suite d'adresses IP / numéros de ports pour les autres
// les joueurs sont classés dans un ordre défini par IpPortComparator

import java.io.*;
import java.util.*;
import java.net.*;

class IpPort {
    InetAddress addr;
    int port;
    public IpPort(InetAddress addr2, int port2) {
	addr = addr2;
	port = port2;
    }
    boolean inferieura(IpPort a) {
	int r1 = addr.toString().compareTo(a.addr.toString());
	if (r1 == 0)
	    return port < a.port;
	else return (r1<0);
    }
}

class IpPortComparator implements Comparator {
    public int compare(Object o11, Object o22) {
	IpPort o1 = (IpPort) o11;
	IpPort o2 = (IpPort) o22;
	int r1 = o1.addr.toString().compareTo(o2.addr.toString());
	if (r1 == 0)
	    return (o1.port - o2.port);
	else return r1;
    }
    public boolean equals(IpPort o1, IpPort o2) {
	return ((o1.addr == o2.addr) && (o1.port == o2.port));
    }
}

class Adversaire extends IpPort {
    Socket s;
    BufferedReader in;
    PrintStream out;
    public Adversaire(InetAddress addr2, int port2) {
	super(addr2,port2);
    }
    public boolean tryconnect () {
	try {
	    s = new Socket(addr,port);
	    in = new BufferedReader(new InputStreamReader(s.getInputStream()));
	    out = new PrintStream(s.getOutputStream());
	    return true;
	} catch (IOException e) {return false;}
    }
    public void acceptconnect () {
	try {
	    s = Allumettes.ss.accept();
	    in = new BufferedReader(new InputStreamReader(s.getInputStream()));
	    out = new PrintStream(s.getOutputStream());
	    // il faudrait vérifier que c'est le bon...
	    System.out.println(" Connecté");
	    // j'attends qu'il ait fini de se connecter à tout le monde :
	    in.readLine();
	} catch (Exception e) {}
    }
    public int joue () throws Exception {
	String a = null;
	while (a == null) { a= in.readLine();}
	System.out.println(a);
	return (Integer.parseInt(a));
    }
    public void attendpret () throws Exception {
	in.readLine();
    }
    public void envoie(int i) {
	out.println(i);
    }
    public String toString() {
	return (addr.toString()+":"+port);
    }
}

class Allumettes {

    static int nombredadv;
    static int nomballum;
    static int maxallum;
    static IpPort ipport;
    static ServerSocket ss;
    static Vector advs;

    private static void broadcaste(int n) {
	for (int i = 0; i<nombredadv; i++) {
	    ((Adversaire)advs.elementAt(i)).envoie(n);
	}
    }
    
    public static void main(String []args) throws Exception {
	// Le programme attend une suite de noms d'hôtes port
	// Le premier est mon nom d'hôte et mon port
	// (j'ai besoin de connaître mon ip pour que tout le monde classe
	// le joueurs dans le même ordre)

	BufferedReader entreeClavier = 
	    new BufferedReader(new InputStreamReader(System.in));

	// parsing des arguments
	ipport = new IpPort(InetAddress.getByName(args[2]), 
			    Integer.parseInt(args[3]));
	nomballum = Integer.parseInt(args[0]);
	maxallum = Integer.parseInt(args[1]);

	advs = new Vector(); 
	for (int i=4; i<args.length; i=i+2) {
	    Adversaire ad = new Adversaire(InetAddress.getByName(args[i]), 
					   Integer.parseInt(args[i+1]));
	    advs.add(ad);
	}
	Collections.sort(advs,new IpPortComparator());
	nombredadv=advs.size();

	// Je me mets toute de suite en attente de connexions :
	ss = new ServerSocket(ipport.port);

	// Je repère ma position dans l'ordre des joueurs
	int monsuivant = 0;
	while ((monsuivant<nombredadv) && 
	       (((Adversaire)advs.elementAt(monsuivant)).inferieura(ipport))) {
	    monsuivant++;
	}
	if (monsuivant<nombredadv) {
	    System.out.println("Je joue avant "+(Adversaire)advs.elementAt(monsuivant));
	}
	else
	    System.out.println("Je joue en dernier");

	// Je parcours du plus grand au moins grand
	// j'accepte ceux qui sont plus grands
	for (int i=nombredadv-1; i>=monsuivant; i--) {
	    System.out.print("Attente de la connexion de "+(Adversaire)advs.elementAt(i));
	    ((Adversaire)advs.elementAt(i)).acceptconnect();
	    System.out.println((Adversaire)advs.elementAt(i)+" a fini ses connexions.");
	}

	// je me connecte à ceux qui sont plus petits que moi
	for (int i=monsuivant-1; i>=0; i--) {
	    System.out.println("Essai de connexion à "+(Adversaire)advs.elementAt(i));
	    while (!((Adversaire)advs.elementAt(i)).tryconnect()) {
		Thread.sleep(1000);
		// System.out.println((Adversaire)advs.elementAt(i)+" ne répond pas");
	    }
	    System.out.println((Adversaire)advs.elementAt(i)+" connecté");
	}

	// Je préviens tout le monde que j'ai fini
	broadcaste(0);

	// J'attends que les plus petits aient fini
	for (int i=monsuivant-1; i>=0; i--) {
	    System.out.print("J'attends que "+(Adversaire)advs.elementAt(i)+" ait fini.");
	    ((Adversaire)advs.elementAt(i)).attendpret();
	    System.out.println(" OK");
	}


	System.out.println("Tout le monde est là.");

	while (nomballum>0) {
	    // J'attends mon tour
	    for (int i=0; ((i<monsuivant) && (nomballum>0)); i++) {
		int r = ((Adversaire)advs.elementAt(i)).joue();
		nomballum -= r;
		System.out.println((Adversaire)advs.elementAt(i)+" prend "+r+" allumettes. Il en reste "
				   +nomballum+".");
		if (nomballum<1) {
		    System.out.println((Adversaire)advs.elementAt(i)+" a perdu");
		    break;
		}
	    }
	    
	    // à moi
	    if (nomballum>0) {
		System.out.println("À toi de jouer. Combien d'allumettes ?");
		int r = Integer.parseInt(entreeClavier.readLine());
		broadcaste(r);
		nomballum -= r;
		System.out.println("Il en reste "+nomballum);
		if (nomballum<1) {
		    System.out.println("Vous avez perdu");
		    Thread.sleep(1000);
		    break;
		}
	    }
	    
	    // Au suivants
	    for (int i=monsuivant; ((i<nombredadv) && (nomballum>0)); i++) {
		int r = ((Adversaire)advs.elementAt(i)).joue();
		nomballum -= r;
		System.out.println((Adversaire)advs.elementAt(i)+" prend "+r+" allumettes. Il en reste "
				   +nomballum+".");
		if (nomballum<1) {
		    System.out.println((Adversaire)advs.elementAt(i)+" a perdu");
		    break;
		}
	    }
	}
    }
}
