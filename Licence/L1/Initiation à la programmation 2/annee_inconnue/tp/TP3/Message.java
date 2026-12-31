public class Message
{
	final String text;
	final String auteur;
	Message(String text, String auteur)
	{
		this.text = text;
		this.auteur = auteur;
	}
	
	void affiche()
	{
		System.out.println(this.auteur + ": " + this.text);
	}
}
