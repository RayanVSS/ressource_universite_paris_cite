import java.util.Scanner ;
public class IfThenElse {
	public static void main ( String [] args ) {
		Scanner myInput = new Scanner ( System.in );
		int n;
		System.out.print(" Donnez - moi un nombre entier : ");
		n = myInput.nextInt();
		if ( n % 2 == 0) 
		{
			System.out.println(" pair ");
		}
		else 
		{
			System.out.println(" impair ");
		}
		System.out.println(" Au revoir ! ");
	}
}