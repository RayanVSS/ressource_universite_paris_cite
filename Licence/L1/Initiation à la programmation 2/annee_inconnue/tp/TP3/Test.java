public class Test
{
	public static void main(String[] args)
	{
		String ps = "Bruh";
		String mdp = "Bruh2";
		String mail = "bruh@bruh.com";
		Utilisateur brother = new Utilisateur(ps, mdp, mail);
		System.out.println(brother.testMotDePasse("bruh"));
		System.out.println(brother.testMotDePasse("Bruh2"));
		
		
		brother.changerMotDePasse("bruh", "Bro");
		brother.changerMotDePasse("Bruh2", "Bro");
		
		System.out.println(brother.testMotDePasse("bruh"));
		System.out.println(brother.testMotDePasse("Bruh2"));
		System.out.println(brother.testMotDePasse("Bro"));
		
		System.out.println(brother.getPseudonyme());
		brother.setPseudonyme("Bro", "bruh@bruh.com", "Brother");
		
		Utilisateur a = new Utilisateur("AlexiAvecUnS", "qliehblkqvjsqjqmelfjkk5461", "alexis@jpasdemel.com");
		
		Salon BoisOnly = new Salon();
		BoisOnly.ajouterUtilisateur(brother);
		BoisOnly.ajouterUtilisateur(a);
		
		BoisOnly.afficheUtilisateurs();
		
		BoisOnly.ajouterMessage(a.ecrireMessage("Do you know da wae?"));
		BoisOnly.ajouterMessage(brother.ecrireMessage("no"));
		BoisOnly.ajouterMessage(a.ecrireMessage("243.131.241.233"));
		BoisOnly.afficher();
		
		BoisOnly.afficheUtilisateurs();
		
		String p = brother.getPseudonyme();
		BoisOnly.exclureUtilisateur(p);
		BoisOnly.afficher();
		
	}
}
