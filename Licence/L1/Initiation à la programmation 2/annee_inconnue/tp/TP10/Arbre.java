public class Arbre
{
	//Descendre pour la partie de TP10
	private Noeud sommet;
	public Arbre(Noeud sommet) 
	{
		this.sommet = sommet ;
	}
	
	/*Il faut l'enlever car il y a 2 constructeurs qui prennent 1 argument chacun, ça fait ambiguïté
	public Arbre() 
	{
		this(null);
	}
	*/
	
	public Arbre(Arbre a)
	{
		if(a == null)//on regarde si a existe
		{
			sommet = null;
		}
		else
		{
			sommet = copierNoeud(a.getSommet());//si oui on recursivement copie toute l'arbre avec une fonction auxiliere
		}
	}
	
	private Noeud copierNoeud(Noeud n)
	{
		if(n == null)//on regard si le noeud est null
		{
			return null;
		}
		Noeud noeud_gauche = copierNoeud(n.getG());
		Noeud noeud_droite = copierNoeud(n.getD());
		int new_etiquette = n.getE();
		return new Noeud(new_etiquette, noeud_gauche, noeud_droite);
		//Chaque fois on fait un nouveau noeud avec le meme 
		//etiquette, fils gauche et fils droite
		//et a la fin, ça va retourner le noeud sommet
	}
	
	public Noeud getSommet()
	{
		return sommet;
	}
	
	public void afficheInfixe()
	{
		sommet.afficheInfixe();
	}
	
	public void affichePrefixe()
	{
		sommet.affichePrefixe();
	}
	
	public void afficheSuffixe()
	{
		sommet.afficheSuffixe();
	}
	
	public int nbDeNoeuds()
	{
		return sommet.nbDeNoeuds();
	}
	
	public int somme()
	{
		return sommet.somme();
	}
	
	public int profondeur()
	{
		return sommet.profondeur();
	}
	
	public boolean recherche(int e)
	{
		return sommet.recherche(e);
	}
	
	
	
	
	//Partie TP10
	
	public void affichePenché()
	{
		if(sommet != null)
		{
			sommet.affiche(0);
		}
	}
	
	public void parcoursLargeur()
	{
		if(sommet != null)
		{
			sommet.parcoursLargeur();
		}
	}

	//profondeur()
	public void parcoursLargeur2()
	{
		if(sommet != null)
		{
			sommet.parcoursLargeur2(profondeur());
		}
	}
}
