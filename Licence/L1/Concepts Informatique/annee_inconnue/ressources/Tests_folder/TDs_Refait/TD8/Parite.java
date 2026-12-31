public class Parite 
{
	public static boolean pair(int n) 
	{ // on suppose que n >= 0
		if(n == 0) // ic = 100 saut conditionnel
		{
			return true;// ic = 101 maj de val de retour
		} 
		else 
		{
			return impair ( n - 1);// ic = 102 appel de impair(n-1)
			// ic = 103 maj de val de retour
		}
	}// ic = 104 sortie de pair

	public static boolean impair(int n) 
	{ // on suppose que n >= 0
		if(n == 0) // ic = 200 saut conditionnel
		{
			return false ;// ic = 201 maj de val de retour
		} 
		else 
		{
			return pair(n - 1) ;// ic = 202 appel de pair(n-1)
			// ic = 203 maj de val de retour
		}
	}// ic = 204 sortie de impair

	public static void main(String[] args) 
	{
		System.out.println(pair(5));// ic = 0 appel de pair(5)
		// ic = 1 retour et print de pair(5)
		System.out.println(impair(5));// ic = 3 appel de impair(5)
		// ic = 4 retour et print de impair(5)
	}// ic = 5 System.exit(0);
}