public class TableRonde
{
	private CellRob courant;
	
	public TableRonde(Robot r)
	{
		courant = new CellRob(r);
		courant.setSuiv(courant);
		courant.setPrec(courant);
	}
	
	public void affiche()
	{
		courant.getRobot().description();
		CellRob cr = courant.getSuiv();
		while(cr != courant && cr != null)
		{
			cr.getRobot().description();
			cr = cr.getSuiv();
		}
	}
	
	public void ajouteRob(Robot r)
	{
		CellRob cr = courant.getPrec();
		cr.setSuiv(new CellRob(r));
		cr.getSuiv().setPrec(cr);
		cr.getSuiv().setSuiv(courant);
		courant.setPrec(cr.getSuiv());
	}
	
	public void supprime(CellRob cr)
	{
		CellRob crp = cr.getPrec();
		CellRob crs = cr.getSuiv();
		if(crs == crp && courant == crs)
		{
			courant = null;
		}
		else
		{
			if(cr == courant)
			{
				courant = crs;
			}
			crp.setSuiv(crs);
			crs.setPrec(crp);
		}
		
	}
	
	public boolean supprimer(int id)
	{
		CellRob cri = courant;
		while(cri != courant.getSuiv())
		{
			if(cri.getRobot().getId() == id)
			{
				supprime(cri);
				return true;
			}
			cri = cri.getSuiv();
		}
		return false;
	}
	
	public boolean supprimer(char c)
	{
		CellRob cri = courant;
		while(cri != courant.getSuiv())
		{
			if(cri.getRobot().getName() == c)
			{
				supprime(cri);
				return true;
			}
			cri = cri.getSuiv();
		}
		return false;
	}
	
	public void setIds()
	{
		CellRob cri = courant;
		int i = 0;
		while(cri != courant && cri.getSuiv() != courant)
		{
			cri.getRobot().setId(i);
			cri = cri.getSuiv();
			i++;
		}
	}
	
	public void chadsDiscussion()
	{
		//Waits for its turn
		//Says maximum 5 things so the others have a chance to speak
		//Finishes his words
		//Refuses to elaborate
		//Leaves
		int words_left;
		boolean flag = true;
		while(flag)
		{
			words_left = courant.getRobot().parle(5);
			if(words_left <= 0)
			{
				flag = supprimer(courant.getRobot().getName());
			}
			else
			{
				courant = courant.getSuiv();
			}
		}
		courant = null;
	}
}