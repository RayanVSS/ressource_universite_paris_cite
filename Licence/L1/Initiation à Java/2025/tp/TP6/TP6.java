public class TP6{
	
	//Les fonctions qui affichent des types de valeurs différents
	public static void printi(int i)
    {
        System.out.println(i);
    }
	
	public static void prints(String i)
    {
        System.out.println(i);
    }
	
	
    public static void printti(int[] t)
    {
        for(int i = 0; i < t.length; i++)
        {
            System.out.print(t[i]);
			System.out.print(" ");
        }
        System.out.println();
    }

    public static void printts(String[] t)
    {
        for(int i = 0; i < t.length; i++)
        {
            System.out.print(t[i]);
			System.out.print(" ");
        }
        System.out.println();
    }

    public static void printtc(char[] t)
    {
        for(int i = 0; i < t.length; i++)
        {
            System.out.print(t[i]);
			System.out.print(" ");
        }
        System.out.println();
    }
	
	
	//Les fonctions qui append a la liste
	public static String[] appends(String[] t, String s)
	{
		String[] newtab = new String[t.length+1];
		for(int i = 0; i < t.length; i++)
		{
			newtab[i] = t[i];
		}
		newtab[newtab.length-1] = s;
		return newtab;
	}
	
	public static char[] appendc(char[] t, char s)
	{
		char[] newtab = new char[t.length+1];
		for(int i = 0; i < t.length; i++)
		{
			newtab[i] = t[i];
		}
		newtab[newtab.length-1] = s;
		return newtab;
	}
	
	public static int[] appendi(int[] t, int s)
	{
		int[] newtab = new int[t.length+1];
		for(int i = 0; i < t.length; i++)
		{
			newtab[i] = t[i];
		}
		newtab[newtab.length-1] = s;
		return newtab;
	}
	
	
	
	
	//Les fonctions qui dit si la valeur existe dans la liste et donne sa position
    public static boolean exists(String[] t, String s)
    {
        for(int i = 0; i < t.length; i++)
        {
            if(t[i].equals(s))
            {
                return true;
            }
        }
        return false;
    }
	
	public static int exists_index(String[] t, String s)
    {
        for(int i = 0; i < t.length; i++)
        {
            if(t[i].equals(s))
            {
                return i;
            }
        }
        return -1;
    }
	
	public static boolean existc(char[] t, char s)
    {
        for(int i = 0; i < t.length; i++)
        {
            if(t[i] == s)
            {
                return true;
            }
        }
        return false;
    }
	
	public static int existc_index(char[] t, char s)
    {
        for(int i = 0; i < t.length; i++)
        {
            if(t[i] == s)
            {
                return i;
            }
        }
        return -1;
    }
    
	//Exercice 1
    public static int LZencode(String s, int[] t, char[] u)
    {
        int i = 0;
		int other_index = 0;
        String temp = "";
        String[] tab_chaine = new String[u.length];
		int index = 0;
        for(int bruh = 0; bruh < tab_chaine.length; bruh++)
        {
            tab_chaine[bruh] = "";
        }
		for(; i < s.length()-1; i++)
        {
			if(!(existc(u, s.charAt(i))) && i < s.length())
			{
				t[other_index] = -1;
				u[other_index] = s.charAt(i);
				tab_chaine[other_index] = String.valueOf(s.charAt(i));
				
			}
			else
			{
				temp = String.valueOf(s.charAt(i));
				while(exists(tab_chaine, temp) && i < s.length()-1)
				{
					i++;
					index = exists_index(tab_chaine, temp);
					temp = temp + String.valueOf(s.charAt(i));
					
				}
				tab_chaine[other_index] = temp;
				u[other_index] = s.charAt(i);
				t[other_index] = index;
			}
			other_index++;
		}
		u[u.length-1] = s.charAt(s.length()-1);
		t[t.length-1] = -1;
		
		
        printts(tab_chaine);
		printtc(u);
		printti(t);
        
        return ++other_index;
    }
	
	//Exercice 2
	public static String LZdecode(int[] t, char[] u)
	{
		String result = "";
		String temp = "";
		int[] indexes = new int[0];
		int index;
		int index_find;
		for(int i = 0; i < t.length; i++)
		{
			temp = "";
			if(t[i] == -1)
			{
				result = result + u[i];
			}
			else
			{
				index = t[i];
				indexes = new int[0];
				indexes = appendi(indexes, i);
				while(index != -1)
				{
					indexes = appendi(indexes, index);
					index = t[index];
					
				}
				for(int j = indexes.length-1; j > -1; j--)
				{
					temp = temp + u[indexes[j]];
				}
				result = result + temp;
			}
		}
		return result;
	}
    
    
    public static void main(String[] args)
    {
        //int[] t = {-1, -1, -1, 0, 3, 2, -1, 4, -1, -1, -1, -1};
        //char[] u = {'l', 'o', 'u', 'a', 'c', 'n', 'e', 'u', 's', 't', 'r', 'e'};
        int[] t = new int[12];
		char[] u = new char[12];
		for(int bruh = 0; bruh < u.length; bruh++)
        {
            u[bruh] = '|';
        }
		
		printi(LZencode("loulalacunelacustre", t, u));
		
		prints(LZdecode(t, u));
    }

}
