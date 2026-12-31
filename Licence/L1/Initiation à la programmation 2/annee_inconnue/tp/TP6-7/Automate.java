import java.util.Random;
class Automate
{
	private Cellule debut;
	private Cellule fin;
	
	Automate(String s)
	{
		Cellule debut = new Cellule(s.charAt(0) == '-');
		Cellule fin = new Cellule(s.charAt(s.length()-1) == '-');
		this.debut = debut;
		this.fin = fin;
		int i = 1;
		Cellule c;
		while(i < s.length())
		{
			c = new Cellule(s.charAt(i) == '-');
			c.setPrecedente(debut);
			debut.setSuivante(c);
			debut = c;
			i++;
		}
		
	}
	
	Automate(int n)
	{
		String s = "";
		int ni;
		Random rand = new Random();
		char ch;
		for(int i = 0; i < n; i++)
		{
			ni = rand.nextInt(2);
			if(ni%2 == 0)
			{
				ch = '#';
			}
			else
			{
				ch = '-';
			}
			s = s + ch;
		}
		
		Cellule debut = new Cellule(s.charAt(0) == '-');
		Cellule fin = new Cellule(s.charAt(s.length()-1) == '-');
		this.debut = debut;
		this.fin = fin;
		int i = 1;
		Cellule c;
		while(i < s.length())
		{
			c = new Cellule(s.charAt(i) == '-');
			c.setPrecedente(debut);
			debut.setSuivante(c);
			debut = c;
			i++;
		}
	}
	
	void aFin(boolean n)
	{
		Cellule c = new Cellule(n);
		if(this.fin != null)
		{
			c.setPrecedente(this.fin);
			this.fin.setSuivante(c);
		}
		this.fin = c;
	}
	
	void aDebut(boolean n)
	{
		Cellule c = new Cellule(n);
		if(this.debut != null)
		{
			c.setSuivante(this.debut);
			this.debut.setPrecedente(c);
		}
		this.debut = c;
	}
	
	void afficher()
	{
		Cellule c = this.debut;
		while(c.getSuivante() != null)
		{
			c.afficher();
			c = c.getSuivante();
		}
		c.afficher();
	}
	
	void nEtapes(int n)
	{
		afficher();
		System.out.println();
		int i = 0;
		while(i != n)
		{
			uneEtape();
			afficher();
			System.out.println();
			i++;
		}
	}
	
	void uneEtape()
	{
		prochaineEtape();
		miseAJour();
	}
	
	void miseAJour()
	{
		Cellule c = this.debut;
		while(c != null)
		{
			c.setNoire(c.getProchainEtat());
			c = c.getSuivante();
		}
	}
	
	void prochaineEtape()
	{
		Cellule c = this.debut;
		boolean p;
		boolean s;
		while(c != null)
		{
			if(c.getPrecedente() == null)
			{
				p = false;
				
			}
			else
			{
				p = c.getPrecedente().getNoire();
			}
			
			if(c.getSuivante() == null)
			{
				s = false;
				
			}
			else
			{
				s = c.getSuivante().getNoire();
			}
			
			
			if((p == c.getNoire()) && (p == s))
			{
				c.setProchainEtat(false);
			}
			else
			{
				c.setProchainEtat(true);
			}
			c = c.getSuivante();
		}
	}
	
}