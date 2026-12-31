public class Prog{
	public static void main ( String [] a ) {
		int k ;// ic = 1
		for(int i = 0;i < 6; i++)// ic = 0, ic = 2, ic = 4
		{
			k += i;// ic = 3
		}// ic = 5
		System.out.println(k);// ic = 6
		System.exit(0);// ic = 7
	}
}


/*
public class Prog{
	public static void main ( String [] a ) {
		int i ;// ic = 0
		int k ;// ic = 1
		while (i < 6)// ic = 2
		{
			k += i;// ic = 3
			i++;// ic = 4
		}// ic = 5
		System.out.println(k);// ic = 6
		System.exit(0);// ic = 7
	}
}
*/