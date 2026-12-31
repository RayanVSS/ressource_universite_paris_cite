public class Utilisateur
{
	private String pseudo;
	private String motDePasse;
	private final String adresseMail;
	Utilisateur(String pseudo, String motDePasse, String adresseMail)
	{
		this.pseudo = pseudo;
		this.motDePasse = motDePasse;
		this.adresseMail = adresseMail;
	}
	boolean testMotDePasse(String mdpent)
	{
		return this.motDePasse.equals(mdpent);
	}
	void changerMotDePasse(String motdePasse, String nouveauMotDePasse)
	{
		if(testMotDePasse(motdePasse))
		{
			this.motDePasse = nouveauMotDePasse;
			System.out.println("Votre mot de passe a été changé.");
		}
		else
		{
			System.out.println("Faux mot de passe.");
		}
	}
	
	String getPseudonyme()
	{
		return this.pseudo;
	}
	
	void setPseudonyme(String mdp, String mail, String nps)
	{
		if(testMotDePasse(mdp) && this.adresseMail.equals(mail))
		{
			this.pseudo = nps;
			System.out.println("Votre pseudo a été changé.");
		}
		else
		{
			System.out.println("Faux mot de passe ou adresse mail.");
		}
	}
	
	
	Message ecrireMessage(String text)
	{
		return new Message(text, this.pseudo);
	}
	
}
