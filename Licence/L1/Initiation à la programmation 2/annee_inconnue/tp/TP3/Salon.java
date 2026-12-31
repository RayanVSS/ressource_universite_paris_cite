public class Salon
{
	Utilisateur[] tabUtilisateur;
	Message[] tabMessage;
	int indexLibreMessage;
	int indexLibreUtilisateur;
	Salon()
	{
		this.tabUtilisateur = new Utilisateur[10];
		this.tabMessage = new Message[30];
		this.indexLibreMessage = 30;
		this.indexLibreUtilisateur = 10;
	}
	
	void afficheUtilisateurs()
	{
		for(Utilisateur u : this.tabUtilisateur)
		{
			if (u != null)
			{
				System.out.println(u.getPseudonyme());
			}
		}
	}
	
	boolean estPresent(Utilisateur u)
	{
		for(Utilisateur user : this.tabUtilisateur)
		{
			if(user == u)
			{
				return true;
			}
		}
		return false;
	}
	
	Utilisateur trouverUtilisateur(String p)
	{
		for (Utilisateur u : this.tabUtilisateur)
		{
			if (u != null)
			{
				if(u.getPseudonyme().equals(p))
				{
					return u;
				}
			}
		}
		return null;
	}
	
	void ajouterUtilisateur(Utilisateur u)
	{
		if (this.indexLibreUtilisateur > 0)
		{
			for(int i = 0; i < 10; i++)
			{
				if(this.tabUtilisateur[i] == null)
				{
					this.tabUtilisateur[i] = u;
					this.indexLibreUtilisateur++;
					break;
				}
			}
		}
	}
	
	void ajouterMessage(Message m)
	{
		if(estPresent(this.trouverUtilisateur(m.auteur)) && this.indexLibreMessage > 0)
		{
			for(int i = 0; i < 30; i++)
			{
				if(this.tabMessage[i] == null)
				{
					this.tabMessage[i] = m;
					this.indexLibreMessage++;
					break;
				}
			}
		}
	}
	
	void afficher()
	{
		for(int i = 0; i < tabMessage.length; i++)
		{
			if(tabMessage[i] != null)
			{
				tabMessage[i].affiche();
			}
		}
	}
	
	
	void exclureUtilisateur(String p)
	{
		Utilisateur u = this.trouverUtilisateur(p);
		for (int i = 0; i < this.tabUtilisateur.length; i++)
		{
			if(this.tabUtilisateur[i] == u)//effacer l'utilisateur
			{
				this.tabUtilisateur[i] = null;
				this.indexLibreUtilisateur++;
				for(int j = i; j < this.tabUtilisateur.length -1; j++)//decaler les utilisateurs
				{
					this.tabUtilisateur[j] = this.tabUtilisateur[j + 1];
				}
				for(int j = 0; j < this.tabMessage.length; j++)//effacer les messages
				{
					if(this.tabMessage[j] != null)
					{
						if(this.trouverUtilisateur(this.tabMessage[j].auteur) == null)
						{
							this.tabMessage[j] = null;
							indexLibreMessage++;
							for(int k = j; k < this.tabMessage.length -1; k++)//decaler les messages
							{
								this.tabMessage[k] = this.tabMessage[k + 1];
							}
						}
					}
				}
			}
		}
	}
}
