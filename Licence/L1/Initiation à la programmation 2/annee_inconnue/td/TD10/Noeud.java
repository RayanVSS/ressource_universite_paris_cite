public class Noeud {
	private Noeud gauche;
	private Noeud droit;
	private String nom;
	// on ne met rien dans les noeuds dans la mesure ou
	// on s’interesse seulement au squelette de l’arbre
	// et pas a son contenu
	public Noeud(Noeud g, Noeud d) 
	{
		this.gauche = g ;
		this.droit = d ;
	}
	
	public Noeud(String nom, Noeud g, Noeud d) //pour faciliter tester, pas dans le TD
	{
		this.gauche = g ;
		this.droit = d ;
		this.nom = nom;
	}
	
	public Noeud getG()
	{
		return gauche;
	}
	public Noeud getD()
	{
		return droit;
	}
	
	public boolean estFeuille()
	{
		return gauche == null && droit == null;
	}
	
	public int nbNoeuds()
	{
		if(!estFeuille())
		{
			if(gauche != null && droit != null)
			{
				return 1 + gauche.nbNoeuds() + droit.nbNoeuds();
			}
			if(gauche != null)
			{
				return 1 + gauche.nbNoeuds();
			}
			if(droit != null)
			{
				return 1 + droit.nbNoeuds();
			}
		}
		return 1;
	}
	
	public void bourgeons()
	{
		if(estFeuille())//si le noeud est une feuille on ajoute 2 feuilles
		{
			gauche = new Noeud(null, null);
			droit = new Noeud(null, null);
		}
		if(gauche != null)//sinon on parcours ses fils s'ils existent
		{
			gauche.bourgeons();
		}
		if(droit != null)
		{
			droit.bourgeons();
		}
	}
	
	public void elagage()
	{
		if(gauche != null)//on regarde d'abord si le fils existe 
		{
			if(gauche.estFeuille())//si le fils dit est une feuille on le "supprime"
			{
				gauche = null;
			}
			else//sinon on continue parcourir l'arbre
			{
				gauche.elagage();
			}
		}
		if(droit != null)
		{
			if(droit.estFeuille())
			{
				droit = null;
			}
			else
			{
				droit.elagage();
			}
		}
	}
	
	public void croissance()
	{
		Noeud temp;//on cree une variable temporaire car on en aura besoin
		if(gauche != null)//si le fils existe
		{
			temp = gauche;//on stock le fils
			gauche = new Noeud(temp, null);//on fait un nouveau fils, avec le fils qu'on vient de stocker, comme sa fils
			temp.croissance();//on continue parcourir depuis le fils qu'on a stocker pour ne pas se repeter
		}
		if(droit != null)
		{
			temp = droit;
			droit = new Noeud(null, temp);
			temp.croissance();
		}
	}
	
	public void decroissance()
	{
		if(gauche != null)//si le fils existe
		{
			if(gauche.getG() != null)//on verifie si le fils de fils dit existe
			{
				gauche = gauche.getG();//si oui on supprime le fils en prenant le fils de fils comme le fils 
			}
			gauche.croissance();//on continue parcourir
		}
		if(droit != null)
		{
			if(droit.getD() != null)
			{
				droit = droit.getD();
			}
			droit.croissance();
		}
	}
	
	public Noeud sousArbre(String chemin)
	{
		if(chemin.length() == 1)//si le chemin est qu'un seul caractere
		{
			if(chemin.equals("g") && gauche != null)
			{//si le dernier caractere est g et le fils gauche existe on renvoie gauche
				return gauche;
			}
			if(chemin.equals("d") && droit != null)
			{//si le dernier caractere est d et le fils droit existe on renvoie droit
				return droit;
			}
			return null;//sinon ça veut dire le chemin n'est pas bon, on renvoie null
		}
		char aller_vers = chemin.charAt(0);//on recupere le prochain direction
		chemin = chemin.substring(1);//on degage le direction qu'on va utiliser de chemin
		//comme ça on peut l'utiliser dans les fonctions de recursion
		Noeud res;//initialisation de resultat a renvoyer
		if(aller_vers == 'g')
		{//si le direction est gauche et le gauche existe
			if(gauche != null)
			{
				res = gauche.sousArbre(chemin);//on continue recursivement vers le gauche
				//en sauvegardant la valeur dans res
			}
			else
			{
				return null;//sinon ça veut dire le chemin n'est pas bon, on renvoie null
			}
		}
		else
		{
			if(droit != null)
			{
				res = droit.sousArbre(chemin);
			}
			else
			{
				return null;
			}
		}
		return res;//on renvoie le resultat
	}
	
	public Noeud implant(String chemin, Noeud n)
	{//meme logique que sousArbre, mais ici on change le fils avec le noeud donné et renvoie le noeud qu'on a changé
		if(chemin.length() == 1)
		{
			Noeud res = null;
			if(chemin.equals("g") && gauche != null)
			{
				res = gauche;
				gauche = n;
				return res;
			}
			if(chemin.equals("d") && droit != null)
			{
				res = droit;
				droit = n;
				return res;
			}
			return res;
		}
		char aller_vers = chemin.charAt(0);
		chemin = chemin.substring(1);
		Noeud res = null;
		if(aller_vers == 'g')
		{
			if(gauche != null)
			{
				res = gauche.implant(chemin, n);
			}
		}
		else
		{
			if(droit != null)
			{
				res = droit.implant(chemin, n);
			}
		}
		return res;
	}
	
	public void ap()//affichage prefix
	{
		System.out.println(this);
		if(gauche != null)
		{
			gauche.ap();
		}
		if(droit != null)
		{
			droit.ap();
		}
	}
	
	public String toString()//Si on dit System.out.println(objet), il va afficher ce qu'on renvoie ici
	{
		return nom;
	}
	
}
