public class Element
{
	private Element suivant;
	private Element precedent;
	
	Element()
	{}
	
	Element getSuivant()
	{
		return suivant;
	}
	
	Element getPrecedent()
	{
		return precedent;
	}
	
	void setSuivant(Element s)
	{
		suivant = s;
	}
	
	void setPrecedent(Element p)
	{
		precedent = p;
	}
}