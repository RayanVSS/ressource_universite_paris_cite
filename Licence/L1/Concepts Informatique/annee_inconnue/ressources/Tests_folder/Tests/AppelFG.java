public class AppelFG {
	static int a = 2; // mem[0]
	static int b = 1; // mem[1]

	public static void f(int i) 
	{
		int tmp = 0; // ic = 100
		if ( i % 2 == 0)  // ic = 101 saut cond.
		{
			a = 3 * a ; // ic = 102
			b = 2 * b ; // ic = 103
		}  // ic = 104 saut incond.
		else 
		{
			tmp = a ; // ic = 105
			a = b ; // ic = 106
			b = tmp ; // ic = 107
		}
	} // ic = 108 sortie du f

	public static int g ( int x , int y ) {
		return x * a + y * b ; // ic = 200 m.a.j val de retour de g
	} // ic = 201 sortie du g

	public static void main ( String [] args ) 
	{
		int [] t = {2 ,3 ,3 ,4}; // ic = 0 mem[2] allouer memoire pour t
		 // ic = 1, 2, 3, 4 init t[0]...
		for(int i = 0; i < 4; i ++) // ic = 5 mem[3] (i = 0), 6 saut cond., 9 i++
		{
			f(t[i]); // ic = 7 appel f
			 // ic = 8 retour de f
		} // ic = 10 saut incond.
		System.out.println( g (1 ,6)); // ic = 11 appel g
		 // ic = 12 retour de g
	} // ic = 13 sortie du main
}
