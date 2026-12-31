import java.util.*;
public class BackTrack
{
	static int taille = 10;
	static boolean found = false;
	
	static boolean isSolutionComplet(String mot)
	{
		//true si mot est solution
		return mot.length() == taille;
	}
	
	static boolean charLegal(String m, char c)
	{
		m += c;
		int t = m.length();
		for(int k = 1; k <= t / 2; k++)
		{
			if(m.substring(t - 2 * k, t - k).equals(m.substring(t-k)))
			{
				return false;
			}
		}
		return true;
	}
	
	static ArrayList<Character> possible(String mot)
	{
		ArrayList<Character> A = new ArrayList<Character>();
		
		for(char c : new char[] {'A', 'B', 'C'})
		{
			if(charLegal(mot, c))
			{
				A.add(c);
			}
		}
		return A;
	}
	
	static void backtrackMot(String mot)
	{
		if(isSolutionComplet(mot))
		{
			//affiche le mot
			System.out.println(mot);
			found = true;
		}
		else
		{
			if(!found)//il faut l'enlever si on veut toutes les possibilités
			{
				for(char c : possible(mot))
				{
					mot += c;
					backtrackMot(mot);
					//retour a trace
					if(mot.length() > 0)
					{
						mot = mot.substring(0, mot.length() - 1);
					}
				}
			}
		}
	}
	
	public static void main(String[] args)
	{
		backtrackMot("ABC");
	}
}