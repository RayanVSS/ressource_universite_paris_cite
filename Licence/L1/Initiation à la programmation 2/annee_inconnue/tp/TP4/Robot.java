public class Robot{
	private final char nom;//lettre entre ’a’ et ’z’
	private int energie;
	private final String texte; //ce qu’il doit dire
	public Robot(char nom, String paroles){
		this.nom = nom;
		// on donne une énergie entre 10 et 20
		energie = 10 + (int)(Math.random() * 11);
		texte = paroles;
	}
	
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