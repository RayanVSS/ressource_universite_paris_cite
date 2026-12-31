public class Exercice1b {
	static void h ( float x , double y ) {
		System . out . println ( " h1 : " + x + " , " + y );
	}
	static void h ( double x , float y ) {
		System . out . println ( " h2 : " + x + " , " + y );
	}
	
	
	static void h ( float x , float y ) {
		System.out.println( " h3 : " + x +" , " + y );
	}
	
	public static void main ( String [] a ) {
		double x = 3.14;
		float y = 1.41f;
		float z = 2.71f;

		h (x , y );
		h (y , x );
		h (z , y) ;
	}
}