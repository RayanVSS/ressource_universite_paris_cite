public class Parite {
	public static boolean pair (int n )
	{ // on suppose que n >= 0
		if ( n == 0) 
		{
			return true ;
		} 
		else 
		{
			return impair ( n - 1) ;
		}
	}

	public static boolean impair (int n )
	{ // on suppose que n >= 0
		if ( n == 0) 
		{
			return false ;
		} 
		else 
		{
			return pair ( n - 1);
		}
	}

	public static void main(String[] args)
	{
	System.out.println(pair(5));
	System.out.println(impair(5));
	}
}