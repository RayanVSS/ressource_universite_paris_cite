public class FactorielleTraduit
{
	public static void main ( String [] a ) {
		int ic = 0;
		int[] mem = new int[100000];// n = mem[0], resultat = mem[1]
		while ( true ) 
		{
			switch (ic++) 
			{
				case 0: mem[0] = 5; break ;
				case 1: mem[1] = 1; break ;
				case 2: 
					if (mem[0] <= 1) 
					{
						ic +=3;
					} 
					break ;
				case 3: mem[1] *= mem[0] ; break ;
				case 4: mem[0]--; break ;
				case 5: ic -= 4; break ;
				case 6: System.out.println(mem[1]); break ;
				case 7: System.exit(0); break;
			}
		}
	}
}