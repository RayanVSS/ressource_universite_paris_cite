public class Liste
{
	private Element premier;
	private Element dernier;
	
	Element getPremier()
	{
		return premier;
	}
	
	Element getDernier()
	{
		return dernier;
	}
	
	void setPremier(Element s)
	{
		premier = s;
	}
	
	void setDernier(Element p)
	{
		dernier = p;
	}
	
	void add(Element e)
	{
		if(premier == null)
		{
			premier = e;
			if(dernier == null)
			{
				dernier = e;
			}
		}
		else if(dernier == null)
		{
			dernier = e;
		}
		else
		{
			dernier.setSuivant(e);
			dernier = e;
		}
		
	}
	
	private int longueurElt(Element e)
	{
		if(e==null)
		{
			return 0;
		}
		else
		{
			return 1 + longueurElt(e.getSuivant());
		}
	}
	
	public int longueur()
	{
		return longueurElt(premier);
	}
}