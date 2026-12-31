public class Paire
{
	private Noeud noeud;
	private int profondeur;
	
	public Paire(Noeud n, int p)
	{
		noeud = n;
		profondeur = p;
	}
	
	public Noeud getN()
	{
		return noeud;
	}
	
	public int getP()
	{
		return profondeur;
	}
}