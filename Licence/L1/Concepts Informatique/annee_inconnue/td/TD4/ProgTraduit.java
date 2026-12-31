public class ProgTraduit {
	public static void main ( String [] a ) {
		int ic = 0;
		static int[] mem = new int[100000];
		while ( true ) 
		{
			System.out.println("-----------------------------------");
			System.out.println("i: " + mem[0] + "\nk: " + mem[1] + "\nic: " + ic);
			switch (ic++) 
			{
				case 0: mem[0] = 0; break ;
				case 1: mem[1] = 0; break ;
				case 2: 
					if (mem[0] >= 6) 
					{
						ic +=3;
					} 
					break ;
				case 3: mem[1] += mem[0] ; break ;
				case 4: mem[0] ++; break ;
				case 5: ic -= 4; break ;
				case 6: System.out.println(mem[1]); break ;
				case 7: System.exit(0); break;
			}
		}
	}
}

/*
//Variante 1
public class ProgTraduit {
	static int[] mem = new int[100000];
	//i = mem[0];
	//k = mem[1];
	public static void main ( String [] a ) {
		int ic = 0;

		while ( true ) 
		{
			switch ( ic ) 
			{
				case 0: mem[0] = 0; ic ++; break ;
				case 1: mem[1] = 0; ic ++; break ;
				case 2: 
					if (mem[0] >= 6) 
					{
						ic +=4;
					} 
					else 
					{
						ic ++;
					} break ;
				case 3: mem[1] += mem[0] ; ic ++; break ;
				case 4: mem[0] ++; ic ++; break ;
				case 5: ic -= 3; break ;
				case 6: System.out.println(mem[1]); ic ++; break ;
				case 7: System.exit (0);
			}
		}
	}
}
*/

/*
//Original
public class ProgTraduit {
	static int i ;
	static int k ;
	public static void main ( String [] a ) {
		int ic =0;

		while ( true ) 
		{
			switch ( ic ) 
			{
				case 0: i =0; ic ++; break ;
				case 1: k =0; ic ++; break ;
				case 2: 
					if (i >=6) 
					{
						ic +=4;
					} 
					else 
					{
						ic ++;
					} break ;
				case 3: k += i ; ic ++; break ;
				case 4: i ++; ic ++; break ;
				case 5: ic -=3; break ;
				case 6: System.out.println(k); ic ++; break ;
				case 7: System.exit (0);
			}
		}
	}
}
*/