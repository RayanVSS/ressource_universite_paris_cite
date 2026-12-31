import java.util.List;//import List
import java.util.LinkedList;//import LinkedList

public class Arbre{
	private Noeud racine;
	
	public Arbre()
	{ 
		racine = null;
	}
	public Arbre(Noeud x)
	{
		racine = x;
	}
	public Arbre copie()
	{
		if (racine==null) 
		{
			return new Arbre();
		}
		else 
		{
			return new Arbre(racine.copie());
		}
	}
	
	public Noeud getRacine()
	{
		return racine;
	}
	
	public void afficheP()
	{
		if(racine != null)
		{
			racine.afficheP();
		}
	}
	
	public static List<Arbre> generation(int h)
	{ // méthode statique
		List<Arbre> réponse = new LinkedList<Arbre>(); // on utilise l’API
		if (h<0) 
		{
			return réponse;
		}
		if (h==0) 
		{ 
			réponse.add(new Arbre());
			return réponse;
		}
		List<Arbre> arbresPP = generation(h-1); // appel récursif
		for(Arbre a: arbresPP)
		{ //notation élégante, vue sur les tableaux
			for (Arbre b: arbresPP)//il y a 2 boucles pour la meme liste, qui fait toutes les combinaisons possibles pour la ligne 57
			{
				Noeud nouv = new Noeud("-",a.copie(),b.copie()); // label arbitraire
				réponse.add(new Arbre(nouv));
			}
		}
		réponse.add(new Arbre()); // le seul manquant
		return réponse;
	}
	
	public boolean estVide()
	{
		return racine == null;
	}
	
	public int size()
	{
		if(estVide())
		{
			return 0;
		}
		return racine.size();
	}
	
	public boolean similaire(Arbre a){
		if(a != null)
		{
			if (estVide() && a.estVide())//si les deux sont vides ça veut dire ils sont similaires
			{
				return true;
			}
			if (estVide() || a.estVide())
			{//si un de deux est vide pendant que l'autre n'est pas ça veut dire ils ne sont pas similaires
				return false;
			}
			return (racine.similaire(a.racine));//on appelle le fonction celle de la racine
		}
		return false;
	}
	
	public int tailleSimilaire()
	{
		if (racine==null) 
		{
			return 0;
		}
		List<Arbre> rencontrés = new LinkedList<Arbre>();
		return racine.plusGrandSimilaire(rencontrés); //transmettre ceux vus
	}
	
	public static Arbre array2Tree(int [] tab)
	{
		return new Arbre (Noeud.array2Noeud(tab,0));
	}
	
	public int hauteur()
	{
		if(estVide())
		{
			return 1;
		}
		return racine.hauteur();
	}
	
	public int [] tree2Array()
	{
		int t[]=new int [(int)Math.pow(2,hauteur())-1];
		// il faut réserver cet espace, faire comme si l’arbre était complet
		for (int i=0;i<t.length;i++) 
		{
			t[i]=-1; // à priori
		}
		if (racine!=null) 
		{
			racine.fill(t,0); // on délègue aux noeuds; 0 est la position courante
		}
		return t;
	}
}