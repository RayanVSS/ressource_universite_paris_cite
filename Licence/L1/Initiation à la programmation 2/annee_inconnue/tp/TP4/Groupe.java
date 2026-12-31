public class Groupe{
	private Cellule chefDeFile;
	
	Groupe()
	{
		this.chefDeFile = null;
	}
	
	Groupe(Cellule c)
	{
		this.chefDeFile = c;
	}
	
	void prendreTete(Robot r)
	{
		if(r.nomCorrect())
		{
			if(this.chefDeFile == null)
			{
				this.chefDeFile = new Cellule(r);
			}
			else
			{
				this.chefDeFile = new Cellule(r, this.chefDeFile);
			}
		}
	}
	
	void affiche()
	{
		if(this.chefDeFile != null)
		{
			Cellule c = this.chefDeFile;
			while(c.getSuivant() != null)
			{
				c.getRobot().description();
				c = c.getSuivant();
			}
			c.getRobot().description();
		}
	}
	
	void ajouteNouveau(Robot r)
	{
		Cellule c = this.chefDeFile;
		while(c.getSuivant() != null)
		{
			c = c.getSuivant();
		}
		c.setSuivant(new Cellule(r));
	}
	
	String bandName()
	{
		String nom = "";
		Cellule c = this.chefDeFile;
		while(c.getSuivant() != null)
		{
			nom = nom + c.getRobot().getName();
			c = c.getSuivant();
		}
		nom = nom + c.getRobot().getName();
		return nom;
	}
	
	void chantez()
	{
		Cellule c = this.chefDeFile;
		while(c.getSuivant() != null)
		{
			c.getRobot().chante();
			c = c.getSuivant();
		}
		c.getRobot().chante();
	}
	
	Groupe couperAPartirDe(char nom)
	{
		Cellule c = this.chefDeFile;
		Cellule temp;
		while(c.getSuivant() != null)
		{
			temp = c.getSuivant();
			if(temp.getRobot().getName() == nom)
			{
				Cellule newpre = c.getSuivant();
				c.setSuivant(null);
				return new Groupe(newpre);
			}
			c = temp;
		}
		return null;
	}
}
