public class Parite_Modifie
{
	public static boolean pair(int n) 
	{ // on suppose que n >= 0
		if(n == 0) // ic = 100 saut conditionnel
		{
			return true;// ic = 101 maj de val de retour
		} 
		else 
		{
			if(n > 0)// ic = 102 saut conditionnel
			{
				return impair(n - 1);// ic = 103 appel de impair(n-1)
				// ic = 104 maj de val de retour
			}
			else
			{
				return impair(n + 1);// ic = 105 appel de impair(n+1)
				// ic = 106 maj de val de retour
			}
		}
	}// ic = 107 sortie de pair

	public static boolean impair(int n) 
	{ // on suppose que n >= 0
		if(n == 0) // ic = 200 saut conditionnel
		{
			return false ;// ic = 201 maj de val de retour
		} 
		else 
		{
			if(n > 0)// ic = 202 saut conditionnel
			{
				return pair(n - 1);// ic = 203 appel de pair(n-1)
				// ic = 204 maj de val de retour
			}
			else
			{
				return pair(n + 1);// ic = 205 appel de pair(n+1)
				// ic = 206 maj de val de retour
			}
		}
	}// ic = 207 sortie de impair

	public static void main(String[] args) 
	{
		System.out.println(pair(5));// ic = 0 appel de pair(5)
		// ic = 1 retour et print de pair(5)
		System.out.println(impair(5));// ic = 2 appel de impair(5)
		// ic = 3 retour et print de impair(5)
		
		System.out.println(pair(-5));// ic = 4 appel de pair(5)
		// ic = 5 retour et print de pair(5)
		System.out.println(impair(-5));// ic = 6 appel de impair(5)
		// ic = 7 retour et print de impair(5)
		
	}// ic = 8 System.exit(0);
}