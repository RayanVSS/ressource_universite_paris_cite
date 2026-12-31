public class Noeud 
{
	private int etiquette;
	private Noeud gauche;
	private Noeud droit;
	
	public Noeud (int etiquette, Noeud g, Noeud d) 
	{
		this.etiquette = etiquette;
		this.gauche = g;
		this.droit = d;
	}
	public Noeud (int etiquette) 
	{
		this (etiquette, null, null);
	}
	
	public int getE()//get etiquette
	{
		return etiquette;
	}
	
	public Noeud getG()//get fils gauche
	{
		return gauche;
	}
	
	public Noeud getD()//get fils droit
	{
		return droit;
	}
	
	public void setG(Noeud g)//get fils gauche
	{
		gauche = g;
	}
	
	public void setD(Noeud d)//get fils droit
	{
		droit = d;
	}
	
	public void afficheInfixe()
	{
		if(gauche != null)
		{
			gauche.afficheInfixe();
		}
		System.out.println(etiquette);
		if(droit != null)
		{
			droit.afficheInfixe();
		}
	}
	
	public void affichePrefixe()
	{
		System.out.println(etiquette);
		if(gauche != null)
		{
			gauche.affichePrefixe();
		}
		if(droit != null)
		{
			droit.affichePrefixe();
		}
	}
	
	public void afficheSuffixe()
	{
		if(gauche != null)
		{
			gauche.afficheSuffixe();
		}
		if(droit != null)
		{
			droit.afficheSuffixe();
		}
		System.out.println(etiquette);
	}
	
	public int nbDeNoeuds()
	{
		int temp = 0;
		if(gauche != null)
		{
			temp += gauche.nbDeNoeuds();
		}
		if(droit != null)
		{
			temp += droit.nbDeNoeuds();
		}
		return 1 + temp;
	}
	
	public int somme()
	{
		/*
		*Ici il y a le boucle le plus simple
		*qui parcour toutes les noeuds.
		*On aura aucun valeur jusqu'au
		*boucle arrive à une feuille,
		*ça veut dire jusqu'à le fonction
		*fini d'executer les recursions et
		*arrive au command "return".
		*Quand la/les feuille finit d'executer
		*leurs parents noeuds finissent aussi
		*leurs execution ses recursions
		*(ex aux lignes 112 et 116) et
		*passe au command "return"(ligne 118)
		*et ça continue comme ça jusqu'à toutes
		*noeuds sont parcourus.
		*/
		int temp = 0;//temp est pour recuperer et stocker les valeurs des recursions.
		if(gauche != null)
		{
			temp += gauche.somme();//On ne peut pas mettre les recursions directement au return
			//                       car on ne sait pas si le noeud fils existe ou pas.
		}
		if(droit != null)
		{
			temp += droit.somme();
		}
		return etiquette + temp;//On fait la somme des valeurs des recursions + celle ce cette noeud
	}
	
	public static int max(int a, int b)
	{
		if(a > b)
		{
			return a;
		}
		return b;
	}
	
	public int profondeur()
	{
		int hd = 0;//hauteur droit
		int hg = 0;//hauteur gauche
		if(droit == null && gauche == null)
		{
			return 1;//si le noeud est un feuille on renvoie que 1(ça va être ajouté a la reste quand le recursion finit)
		}
		else
		{
			if(gauche != null)//recursion vers le fils noeud gauche s'il existe
			{
				hg = 1 + gauche.profondeur();//le noeud courant(1) + le profondeur de fils noeud gauche
			}
			if(droit != null)//recursion vers le fils noeud droit s'il existe
			{
				hd = 1 + droit.profondeur();//le noeud courant(1) + le profondeur de fils noeud droit
			}
			return max(hg, hd);//on renvoie celui qui est plus grand parmi les profondeurs(gauche et droit)
		}
	}
	
	public boolean recherche(int e)
	{
		boolean temp = false;
		if(gauche != null)
		{
			temp = temp || gauche.recherche(e);
		}
		if(droit != null)
		{
			temp = temp || droit.recherche(e);
		}
		return (etiquette == e) || temp;
	}
}
