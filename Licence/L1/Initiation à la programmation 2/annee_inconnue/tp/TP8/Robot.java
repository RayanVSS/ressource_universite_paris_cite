public class Robot{
	private final char nom;//lettre entre ’a’ et ’z’
	private int energie;
	private final String texte; //ce qu’il doit dire
	
	static int nbRob;
	private int id;
	private int np;
	
	public Robot(char nom, String paroles)
	{
		this.nom = nom;
		// on donne une énergie entre 10 et 20
		energie = 10 + (int)(Math.random() * 11);
		texte = paroles;
		np = paroles.length();
	}
	
	// TP8
	public boolean finiDeParler()
	{
		return np == 0;
	}
	
	public int parle(int n)
	{
		int i = texte.length() - np;
		//System.out.println("Robot " + nom + " est en train de parler: ");
		
		for(int j = 0; j < n; j++)
		{
			if((i < n + np) && (i < texte.length()))
			{
				System.out.print(texte.charAt(i));
				i++;
			}
			else
			{
				j = n;
			}
		}
		np -= i;
		if(np < 0)
		{
			np = 0;
		}
		//System.out.println();
		//System.out.println("Robot " + nom + " a fini parler, son np est " + np);
		return np;
	}
	
	public void setId(int i)
	{
		id = i;
	}
	
	public int getId()
	{
		return id;
	}
	
	public int getNp()
	{
		return np;
	}
	
	
	
	
	
	
	
	
	// TP4
	void description()
	{
		System.out.println("Robot " + this.nom + " dit " + texte + " quand il parle et a " + energie + " points d’énergie");
	}
	
	boolean nomCorrect()
	{
		return this.nom > 96 && this.nom < 123;
	}
	
	void chante()
	{
		if(this.energie >= 10)
		{
			this.energie -= 10;
			for(char i = this.nom; i > 96; i--)
			{
				System.out.print(this.texte);
			}
			System.out.println();
		}
	}
	
	String getText()
	{
		return texte;
	}
	
	int getEnergy()
	{
		return energie;
	}
	
	char getName()
	{
		return this.nom;
	}
	
	
}