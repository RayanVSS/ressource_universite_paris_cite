import java.util.Scanner ;
public class IfThenElseTraduit {
	static Scanner myInput = new Scanner ( System.in );
	public static void main ( String [] a ) {
		int ic = 0;
		int[] mem = new int[100000];// n = mem[0]
		while ( true ) 
		{
			switch (ic++) 
			{
				case 0: mem[0] = 0; break ;
				case 1: System.out.print(" Donnez - moi un nombre entier : "); break ;
				case 2: mem[0] = myInput.nextInt(); break ;
				case 3: 
				if (!(mem[0] % 2 == 0))
				{
					ic += 1;
				}
				break;
				case 4: System.out.println(" pair "); ic++; break ;
				case 5: System.out.println(" impair "); break ;
				case 6: System.out.println(" Au revoir ! "); break;
				case 7: System.exit(0); break;
			}
		}
	}
}