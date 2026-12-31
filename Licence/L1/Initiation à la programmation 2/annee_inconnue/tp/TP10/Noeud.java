import java.util.LinkedList;

public class Noeud 
{
	//Descendre pour la partie de TP10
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
	
	
	
	
	//Partie TP10
	
	public void espace(int n)
	{
		for(int i = 0; i < n; i++)
		{
			System.out.print(" ");
		}
	}
	public void affiche(int n)
	{
		if(droit != null)
		{
			droit.affiche(n+1);
		}
		espace(n);
		System.out.println(etiquette);
		if(gauche != null)
		{
			gauche.affiche(n+1);
		}
	}
	
	/*
	// Adds the specified element as the tail
	// ( last element ) of this list .
	boolean offer ( E e );
	
	// Retrieves and removes the head
	// ( first element ) of this list .
	E poll ();
	
	// test du vide
	boolean isEmpty ();
	*/
	
	public void parcoursLargeur()
	{
		LinkedList<Noeud> ma_file = new LinkedList<Noeud>(); // définie pour stocker des Noeuds
		Noeud actuel;
		ma_file.offer(this); // opération d’ajout, this sera le point de départ
		while(!ma_file.isEmpty())
		{
			actuel = ma_file.poll(); // opération de retrait
			System.out.print(actuel.getE()); // en premier
			if (actuel.getG() != null ) 
			{
				ma_file.offer(actuel.getG()); // en second
			}
			if (actuel.getD() != null ) 
			{
				ma_file.offer(actuel.getD()); // en troisième
			}
		}
	}
	
	public void parcoursLargeur2(int p)
	{//absolute mess
		LinkedList<Paire> ma_file = new LinkedList<Paire>(); // définie pour stocker des Noeuds
		Paire actuel;
		ma_file.offer(new Paire(this, 0)); // opération d’ajout, this sera le point de départ
		int niveau = 0;
		int espaces = (int) Math.pow(2, p-1)-1;
		while(!ma_file.isEmpty())
		{
			
			actuel = ma_file.poll(); // opération de retrait
			if(niveau != actuel.getP())
			{
				niveau = actuel.getP();
				System.out.println();
			}
			espace(espaces);
			System.out.print(actuel.getN().getE()); // en premier
			espaces = (int) Math.pow(2, p-1)-1;
			if(actuel.getN().getG() != null) 
			{
				ma_file.offer(new Paire(actuel.getN().getG(), niveau+1)); // en second
				espaces -= (int) Math.pow(2, p-1)/p+2;
			}
			else
			{
				espaces++;
			}
			if(actuel.getN().getD() != null) 
			{
				ma_file.offer(new Paire(actuel.getN().getD(), niveau+1)); // en troisième
				espaces -= (int) Math.pow(2, p-1)/p+2;
			}
			else
			{
				espaces++;
			}
			p--;
		}
	}
}
