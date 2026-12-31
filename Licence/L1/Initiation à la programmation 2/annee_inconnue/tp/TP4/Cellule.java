public class Cellule{
	private Robot rob;
	private Cellule suivant;
	
	Cellule(Robot r, Cellule c)
	{
		this.rob = r;
		this.suivant = c;
	}
	
	Cellule(Robot r)
	{
		this(r, null);
	}
	
	Cellule getSuivant()
	{
		return this.suivant;
	}
	
	Robot getRobot()
	{
		return this.rob;
	}
	
	void setSuivant(Cellule c)
	{
		this.suivant = c;
	}
}