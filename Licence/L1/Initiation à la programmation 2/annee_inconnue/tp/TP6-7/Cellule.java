class Cellule
{
	private Cellule precedente;
	private Cellule suivante;
	private boolean noire;
	private boolean prochainEtat;
	
	Cellule(boolean noire)
	{
		this.noire = noire;
		this.precedente = null;
		this.suivante = null;
		this.prochainEtat = false;
	}
	
	boolean getProchainEtat()
	{
		return prochainEtat;
	}
	void setProchainEtat(boolean b)
	{
		this.prochainEtat = b;
	}
	
	Cellule getSuivante()
	{
		return this.suivante;
	}
	void setSuivante(Cellule c)
	{
		this.suivante = c;
	}
	
	Cellule getPrecedente()
	{
		return this.precedente;
	}
	void setPrecedente(Cellule c)
	{
		this.precedente = c;
	}
	
	boolean getNoire()
	{
		return this.noire;
	}
	void setNoire(boolean n)
	{
		this.noire = n;
	}
	
	void afficher()
	{
		if(this.noire)
		{
			System.out.print("-");
		}
		else
		{
			System.out.print("#");
		}
	}
}