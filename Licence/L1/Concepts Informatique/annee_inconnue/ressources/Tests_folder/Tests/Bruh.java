public class Bruh {
	static int a = 2; // mem[0]
	static int b = 1; // mem[1]

	public static void f ( int i ) 
	{
		int tmp = 0; // ic = 100
		if ( i % 2 == 0) // ic = 101 saut conditionnel
		{
			a = 3 * a ; // ic = 102
			b = 2 * b ; // ic = 103
		} // ic = 104 saut inconditionnel
		else
		{
			tmp = a; // ic = 105
			a = b; // ic = 106
			b = tmp; // ic = 107
		}
	} // ic = 108 sortie de g

	public static int g ( int x , int y ) 
	{
		return x * a + y * b ; // ic = 200 maj val de retour de g 
	} // ic = 201 sortie de g

	public static void main ( String [] args ) {
		int [] t = {2 ,3 ,3 ,4}; // ic = 0 -> allouer memoire pour t(mem[2])
		// ic = 1, 2, 3, 4 pour les elements
		for (int i = 0; // ic = 5 mem[3]
		i < 4; // ic = 6 saut cond.
		i ++) // ic = 9 mem[3]++
		{
			f ( t [ i ]); // ic = 7, appel de fonc f
			// ic = 8 retour de f
		} // ic = 10 sortie inconditionnel
		System.out.println( g (1 ,6)); // ic = 11 appel de g
		// ic = 12 retour de g
	} // ic = 13 sortie de main
}
