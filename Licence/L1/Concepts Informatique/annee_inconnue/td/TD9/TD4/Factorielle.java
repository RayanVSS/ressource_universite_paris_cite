public class Factorielle
{
	public static void main(String[] args)
	{
		int n = 5;
		int resultat = 1;
		while (n > 1)
		{
			resultat *= n;
			n--;
		}
		System.out.println(resultat);
	}
}