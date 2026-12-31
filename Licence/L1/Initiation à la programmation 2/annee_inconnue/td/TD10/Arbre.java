public class Arbre {
	private Noeud racine;
	private String nom;
	public Arbre() 
	{ 
		this.racine = null; 
	}
	public Arbre(Noeud n) 
	{
		this.racine = n;
	}
	
	public Arbre(String nom, Noeud n)//pour faciliter tester, pas dans le TD
	{
		this.nom = nom;
		racine = n;
	}
	
	public Noeud getRacine()
	{
		return racine;
	}
	
	public void setRacine(Noeud n)
	{
		racine = n;
	}
	
	public int bourgeons()
	{
		if(racine != null)//si la racine n'est pas nul on peut faire les operations
		{
			int avant = nbNoeuds();//avoir le nombre avant pour comparer
			racine.bourgeons();
			return nbNoeuds() - avant;//retourner la difference de maintenant et avant
		}
		return 0;//sinon comme il n'y aura pas de difference, on retourne 0
	}
	
	public int elagage()
	{
		if(racine != null)//si la racine n'est pas nul on peut faire les operations
		{
			if(racine.estFeuille())//s'il y a que la racine, on peut supprimer la racine et retourner 1
			{//car on ne peut pas supprimer la racine depuis la racine
				racine = null;
				return 1;
			}
			else//sinon on fait l'operation
			{
				int avant = nbNoeuds();//stocker le nombre avant pour comparer apres
				racine.elagage();
				return avant - nbNoeuds();//renvoyer la difference
			}
		}
		return 0;//sinon comme il n'y aura pas de difference, on retourne 0
	}
	
	public int croissance()
	{
		if(racine != null)//si la racine n'est pas nul on peut faire les operations
		{
			int avant = nbNoeuds();//avoir le nombre avant pour comparer
			racine.croissance();
			return nbNoeuds() - avant;//retourner la difference de maintenant et avant
		}
		return 0;//sinon comme il n'y aura pas de difference, on retourne 0
	}
	
	public int decroissance()
	{
		if(racine != null)//si la racine n'est pas nul on peut faire les operations
		{
			int avant = nbNoeuds();//avoir le nombre avant pour comparer
			racine.decroissance();
			return avant - nbNoeuds();//retourner la difference de maintenant et avant
		}
		return 0;//sinon comme il n'y aura pas de difference, on retourne 0
	}
	
	
	public int nbNoeuds()
	{
		if(racine != null)
		{
			return racine.nbNoeuds();
		}
		return 0;
	}
	
	public Arbre sousArbre(String chemin)
	{
		if(racine != null)
		{
			return new Arbre(racine.sousArbre(chemin));
		}
		return new Arbre();
	}
	
	public void greffe(Arbre a, String chemin)
	{
		if(racine != null)
		{
			Arbre newracine = sousArbre(chemin);
			if(newracine != null)
			{
				a.setRacine(newracine.getRacine());
			}
		}
	}
	
	private Noeud implant(String chemin, Noeud n)
	{
		if(racine != null)
		{
			return racine.implant(chemin, n);
		}
		else
		{
			if(chemin.equals(""))
			{
				racine = n;
				return racine;
			}
		}
		return null;
	}
	
	public void echange(String chemin1, String chemin2) 
	{
		if(racine != null)
		{
			Arbre a1 = sousArbre(chemin1);
			Arbre a2 = sousArbre(chemin2);
			System.out.println(a1.getRacine());
			System.out.println(a2.getRacine());
			if(a1.getRacine() != null && a2.getRacine() != null)
			{
				System.out.println("En train de faire l'echange");
				Noeud sous_noeud_1 = implant(chemin1, a2.getRacine());//n3
				System.out.println("echange 1 fini");
				Noeud sous_noeud_2 = implant(chemin2, a1.getRacine());//n2
				System.out.println("echange 2 fini");
			}
		}
	}
	
	public void ap()//affichage prefix
	{
		if(racine != null)
		{
			racine.ap();
		}
	}
	
	public String toString()//Si on dit System.out.println(objet), il va afficher ce qu'on renvoie ici
	{
		return nom;
	}
	
}