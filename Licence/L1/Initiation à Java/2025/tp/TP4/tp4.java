public class tp4
{
	//Les fonctions pour afficher les tableaux etc car je deteste ecrire System.out.println();
	public static void printtint(int[] tab)
    {
        for(int i = 0; i < tab.length; i++)
        {
            System.out.print(tab[i]);
            System.out.print(" ");
        }
        System.out.println();
    }
	
	public static void printtchar(char[] tab)
	{
        for(int i = 0; i < tab.length; i++)
        {
            System.out.print(tab[i]);
            System.out.print(" ");
        }
        System.out.println();
    }
	
	public static void prints(String s)
    {
        System.out.println(s);
    }
	
	public static void printi(int n)
    {
        System.out.println(n);
    }
	
	public static void printb(boolean b)
    {
        System.out.println(b);
    }
	
	//Exercice 1
    public static boolean search(int[] tab, int x)
    {
        for(int i = 0; i < tab.length; i++)//on parcours le tableau
        {
            if(tab[i] == x)//si on trouve l'element
            {
                return true;//on retourne vrai
            }
        }
        return false;//si le tableau est parcouru et on n'a pas trouvé l'élement, ça veut dire qu'il n'est pas dans le tableau. On retourne false.
    }

    public static int[] union(int[] tab1, int[] tab2)
    {
        int[] newtab = new int[tab1.length + tab2.length];//on cree un tableau qui peut prendre toutes les élements de deux tableaux
        int i = 0;//on crée un compteur. On ne le crée pas dans le boucle for, car on va l'utiliser après pour la indexe de newtab.
        for(;i < tab1.length; i++)//on ajoute ta1 à newtab
        {
            newtab[i] = tab1[i];
        }
        for(int j = 0; j < tab2.length; j++)//on parcours tab2 pour ajouter ses certains élements à newtab
        {
            if(!search(newtab, tab2[j]))//on vérifie que l'élement n'existe pas dans newtab
            {
                newtab[i] = tab2[j];//après qu'on vérifie, on l'ajoute à newtab
                i++;//comme on a ajouté l'élement, on peut augmenter la valeur de l'indexe de newtab
            }
        }
        int[] newertab = new int[i];//on crée un newertab pour se dégager des parties vidés(remplis avec 0s) de newtab. On a utilisé i car il y a i nombre des élements différents.
        for(i = 0; i < newertab.length; i++)
        {
            newertab[i] = newtab[i];//on ajoute les élements à newertab.
        }
        return newertab;//on retourne newertab
    }

	
	//Exercice 2
    public static int[] shift1(int[] tab)
    {
        int temp = 0;//on crée une variable pour garder l'élement de tab.
        int temp2 = tab[tab.length - 1];//même que temp, mais elle a déjà la valeur de la dernière élement de tab. 
        for(int i = 0; i < tab.length; i++)//on parcours le tab
        {
            temp = tab[i];//on garde l'élement qu'on va changer pour le déplacer au prochain place dans le tab.
            tab[i] = temp2;//on associe temp2 au tab, au place d'où on a gardé l'élement
            temp2 = temp;//on donne l'élement qu'on a gardé à temp2 pour mettre au prochain place.
        }
        return tab;//on retourne le tab
    }

    public static int[] shift(int[] tab, int n)
    {
        if(n > 0)//si n est positif, on fait le même chose que shift1
        {
            for(; n > 0; n--)
            {
                int temp = 0;
                int temp2 = tab[tab.length - 1];
                for(int i = 0; i < tab.length; i++)
                {
                    temp = tab[i];
                    tab[i] = temp2;
                    temp2 = temp;
                }
            }
        }
        else//si c'est pas le cas, on utilise la même stratégie mais inversée. on commence de la fin et on avance vers le début
        {
            for(; n < 0; n++)
            {
                int temp = 0;
                int temp2 = tab[0];
                for(int i = tab.length - 1; i >= 0; i--)
                {
                    temp = tab[i];
                    tab[i] = temp2;
                    temp2 = temp;
                }
            }
        }
        return tab;//on retourne notre tab
    }
    
	//Exercice 3
    public static int[] fibonacci(int n)
    {
        int[] tab = new int[n];//on crée un tableau de longueur de n
        int f1 = 0;//on crée nos variables qui continue la suite fibonacci
        int f2 = 1;
		int f3 = 1;
        for(int i = 0;i < n; i++)
        {
            tab[i] = f1;//on assigne notre valeur à tab
            f1 = f2;//on décale les valeurs
			f2 = f3;
            f3 = f1 + f2;//on crée notre nouveau valeur à assigne après 3 boucles
            
        }
        return tab;//on retourne notre tout frais tableau rempli avec les nombres de fibonacci.
    }
	
	//Exercice 4
	public static String letters2word(char[] tab)
	{
		String result = "";
		for(int i = 0; i < tab.length; i++)
		{
			result = result + tab[i];
		}
		return result;
	}
	
	public static String stutterword(char[] tabch, int[] tabint)
	{
		String result = "";
		for(int i = 0; i < tabch.length; i++)
		{
			for(int j = 0; j < tabint[i]; j++)
			{
				result = result + tabch[i];
			}
		}
		return result;
	}
	
	public static char[] word2letters(String s)
	{
		char[] result = new char[s.length()];
		
		for(int i = 0; i < s.length(); i++)
		{
			result[i] = s.charAt(i);
		}
		return result;
	}
	
	public static char[] letters(String s)
	{
		char[] result = new char[s.length()];
		//char[] result = word2letters(s);
		
		for(int i = 0; i < s.length(); i++)
		{
			result[i] = s.charAt(i);
		}
		int counter = 0;
		//for(int i = )
		return result;
	}
	//Sorry -Gordon- the letters function, you'll have to wait just after the test.
	
	
	//Exercice 6
	public static int position(int[] tab, int n)
	{
		int index = 0;
		while(tab[index] < n)
		{
			index++;
			if(index > tab.length - 1)
			{
				return index;
			}
		}
		return index;
	}
	
	public static int[] insert(int[] tab, int index, int n)
	{
		int[] result = new int[tab.length + 1];
		int i = 0;
		for(; i < index; i++)
		{
			result[i] = tab[i];
		}
		result[i] = n;
		i++;
		for(; i < result.length; i++)
		{
			result[i] = tab[i - 1];
		}
		return result;
	}
	
	public static int[] sort(int[] tab)
	{
		int[] result = {};
		int temp;
		for(int i = 0; i < tab.length; i++)
		{
			temp = tab[i];
			if(result.length == 0)//s'il n'y a pas d'elements dans result, on ajoute directement l'element pour eviter l'erreur
			{
				result = insert(result, 0, temp);
			}
			else{
				for(int j = 0; j < result.length; j++)//on trouve la place de temp dans result
				{
					if(result[j] > temp)
					{
						result = insert(result, j, temp);
						j = result.length;//pour terminer le boucle
					}
				}
			}
		}
		return result;
		
	}
	
    public static void main(String []args)
    {
		//Exercice 1
		int[] tab = {6, 20, 12, 1000, 8};
		printb(search(tab, 12));
        printb(search(tab, 50));
		
		int[] tab1 = {6, 20, 12, 1000, 8};
        int[] tab2 = {2, 8, 6, 7, 12};
        int[] tab3 = union(tab1, tab2);
        printtint(tab3);
		
		//Exercice 2
        printtint(shift(tab3, 2));
        printtint(shift(tab3, -2));
        printtint(shift(tab3, -2));
		
		//Exercice 3
        printtint(fibonacci(10));
		
		//Exercice 4
		char[] tab4 = {'p', 'l', 'a', 'c', 'a', 'r', 'd'};
		
		prints(letters2word(tab4));
		
		char[] tab41 = {'a', 'b', 'c', 'd'};
		int[] tab42 = {2, 2, 3, 4};
		prints(stutterword(tab41, tab42));
		
		printtchar(word2letters("placard"));
		
		//Exercice 6
		int[] tab6 = {0,2,4,6,7,8};
		printi(position(tab6, 1));
		printi(position(tab6,-5));
		printi(position(tab6, 10));
		
		int[] tab61 = {2,5,4,3};
		printtint(insert(tab61, 0, 1));
		printtint(insert(tab61, 2, 100));
		
		int[] tab62 = {40,1,20,3,8,6};
		printtint(sort(tab62));// renvoie {1,3,6,8,20,40}

    }
}