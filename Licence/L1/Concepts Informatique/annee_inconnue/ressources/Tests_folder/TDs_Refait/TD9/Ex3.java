import java.util.*;
public class Ex3
{
	static int taille = 7;
	static boolean trouve = false;
	
	static boolean isSolutionComplet(String mot)
	{
		//true si mot est solution
		return mot.length() == taille;
	}
	
	static boolean charLegal(String m, char c)
	{//verification d'un seul caractere(est-ce qu'on peut ajouter ce caractere au mot?)
		m = m + c;
		for(int i = 1; i <= m.length()/2; i++)
		{
			String group_a_comparer = m.substring(m.length()-i);//Ex: ABCDEF -> EF pour i = 1
			String group_a_comparer2 = m.substring(m.length()-(i*2), m.length()-i);//Ex: ABCDEF -> CD
			
			boolean bool = group_a_comparer.equals(group_a_comparer2);//comparaison de deux groups
																
			if(bool)
			{
				return false;//s'il y a redoublant on renvoie false
			}
		}
		return true;//s'il y a pas de redoublant on renvoie true
	}
	
	static ArrayList<Character> possible(String mot)
	{
		ArrayList<Character> res = new ArrayList<Character>();//creation de tableau a renvoyer
		
		char[] poss = new char[] {'A', 'B', 'C'};//creation de tableau des caracteres possibles avant filtrer
		
		for(char c : poss)
		{
			if(charLegal(mot, c))//filtre de caractere possible
			{
				res.add(c);//si le caractere est bien possible, on l'ajoute dans le tableau a renvoyer
			}
		}
		
		return res;
	}
	
	static void backtrackMot(String mot)
	{
		if(isSolutionComplet(mot))//verification de solution
		{
			System.out.println(mot);//affiche ou ajoute au tab de solutions
			trouve = true;
		}
		else
		{
			if(true)
			{
				for(char c : possible(mot))//on parcours chaque caractere possible
				{
					mot = mot + c;//ajout de caractere possible
					backtrackMot(mot);// recursion pour essayer les autres caracteres ou pour savoir si on a le solution
					mot = mot.substring(0, mot.length()-1);//on efface le caractere ajouté
				}
			}
		}
	}
	
	public static void main(String[] args)
	{
		backtrackMot("ABC");
	}
}