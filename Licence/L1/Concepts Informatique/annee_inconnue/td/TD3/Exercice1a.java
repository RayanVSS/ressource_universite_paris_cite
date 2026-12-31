public class Exercice1a {
	static void f ( double x ) {
		System . out . println ( " double : " + x );
		x ++;
	}
	
	static void f ( float x ) {
		System . out . println ( " float : " + x );
		x --;
	}

	static double g ( double x , double y ) {
		return x + y ;
	}

	public static void main ( String [] a ) {
		double x = 3.14;
		double y = 1.414213562373095;
		f ( x );
		f (3.14);
		f ( y );
		System . out . println ( x );
		System . out . println ( y );
		System . out . println ( g (y , x ));
	}
}