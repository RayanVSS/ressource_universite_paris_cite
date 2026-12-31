import java.util.List;

public class Noeud{
	private String content;//pour simplifier, on dit que content est de type String
	private Noeud filsD;
	private Noeud filsG;
	
	public Noeud(String x, Noeud a, Noeud b)
	{ 
		content=x; 
		filsG=a; 
		filsD=b;
	}
	
	public Noeud(String x, Arbre a, Arbre b)
	{ 
		content=x; 
		filsG=a.getRacine();
		filsD=b.getRacine();
	}
	
	public Noeud(int x, Noeud a, Noeud b)
	{ 
		content=Integer.toString(x); 
		filsG=a; 
		filsD=b;
	}
	
	public Noeud(int x, Arbre a, Arbre b)
	{ 
		content=Integer.toString(x); 
		filsG=a.getRacine();
		filsD=b.getRacine();
	}
	
	public Noeud(String x)
	{
		content = x;
	}
	
	//Getters
	public String getContent()
	{
		return content;
	}
	
	public Noeud getFD()
	{
		return filsD;
	}
	
	public Noeud getFG()
	{
		return filsG;
	}
	//Fin de Getters
	
	public Noeud copie()
	{
		return new Noeud(content,
		(filsG!=null)?filsG.copie():null , // notation pratique ici
		(filsD!=null)?filsD.copie():null );// (Condition) ? faitSiTrue : faitSiFalse
	}
	
	public void afficheP()//affiche prefixe
	{
		System.out.println(content);
		if(filsG != null)
		{
			filsG.afficheP();
		}
		if(filsD != null)
		{
			filsD.afficheP();
		}
	}
	
	public boolean estFeuille()
	{
		return filsD == null && filsG == null;
	}
	
	public int size()
	{
		int size_g = 0, size_d = 0;
		if(filsG != null)
		{
			size_g = filsG.size();
		}
		if(filsD != null)
		{
			size_d = filsD.size();
		}
		return 1 + size_d + size_g;
	}
	
	public boolean similaire(Noeud x)
	{
		if (x==null)//comparaison d'existence
		{
			return false;
		}
		if (content!=x.content)//comparaison des contents
		{
			return false;
		}
		if (estFeuille() && x.estFeuille())//comparaison si les deux sont des feuilles
		{
			return true;
		}
		if ((filsD==null && x.filsD!=null) || (filsG==null && x.filsG!=null))//comparaison d'existence des feuilles
		{
			return false;
		}
		boolean testg=true, testd=true;
		if (filsG!=null)
		{
			testg=filsG.similaire(x.filsG);//recursion vers le fils gauche
		}
		if (filsD!=null) 
		{
			testd=filsD.similaire(x.filsD);//recursion vers le fils droite
		}
		return (testg && testd);//si les deux cotes sont similaires donc le noeud est similaire
	}
	
	public int plusGrandSimilaire(List<Arbre> rencontrés) 
	{
		Arbre current=new Arbre(this); // passage de noeud à arbre
		int m=0;
		if (contient(rencontrés,current)) 
		{
			m=current.size();// écrire ’contient’
		}
		else 
		{
			rencontrés.add(current);
		}
		if (filsG!=null) 
		{
			m=Math.max(m,filsG.plusGrandSimilaire(rencontrés));
		}
		if (filsD!=null) 
		{
			m=Math.max(m,filsD.plusGrandSimilaire(rencontrés));
		}
		return m;
	} // Remarquez le partage des références : rencontrés croît
	
	
	private static boolean contient(List<Arbre> rencontrés, Arbre current) {
		for (Arbre x:rencontrés)
		{
			if (x.similaire(current)) 
			{
				return true;
			}
		}
		return false;
	}
	
	public static Noeud array2Noeud(int[] tab, int pos) 
	{
		if (pos>= tab.length || tab[pos]==-1) 
		{
			return null;
		}
		return new Noeud( tab[pos] ,
		array2Noeud(tab,2*pos+1) ,//pos de fils gauche est 2*i+1
		array2Noeud(tab,2*pos+2));//pos de fils droite est 2*i+2
	}
	
	
	public int max(int a, int b)
	{
		if(a > b)
		{
			return a;
		}
		return b;
	}
	
	public int hauteur()
	{
		int size_g = 0, size_d = 0;
		if(filsG != null)
		{
			size_g = filsG.hauteur();
		}
		if(filsD != null)
		{
			size_d = filsD.hauteur();
		}
		return 1 + max(size_d, size_g);
	}
	
	public void fill(int[] t, int i) {
		t[i]=Integer.parseInt(content);
		// le noeud et son argument i changent de manière synchronisée
		if (filsG!=null) 
		{
			filsG.fill(t, 2*i+1);
		}
		if (filsD!=null) 
		{
			filsD.fill(t, 2*i+2);
		}
	}


}