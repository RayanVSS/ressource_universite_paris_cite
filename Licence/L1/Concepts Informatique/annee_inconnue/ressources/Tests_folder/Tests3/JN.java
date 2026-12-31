public class JN
{
	JN()
	{
		
	}
	static class AB
	{
		AB()
		{
			
		}
	}
	
	
	static boolean[] mem = new boolean[10000000];
	static boolean[] flag = new boolean[10000000];
	
	
	public static boolean gagnant(int n)
	{
		if(n < 4)
		{
			return G(n);
		}
		return gagnant(n-1) || gagnant(n-2) || gagnant(n-3);
	}
	
	public static boolean G(int n)
	{
		if(n == 1)
		{
			return false;
		}
		if(n == 2 || n == 3)
		{
			return true;
		}
		return true;
	}
	
	public static boolean gagnantRapide(int n)
	{
		if(!flag[n])
		{
			if(n == 1)
			{
				mem[n] = false;
				flag[n] = true;
				return false;
			}
			if(n == 2 || n == 3)
			{
				mem[n] = true;
				flag[n] = true;
				return true;
			}
			return gagnantRapide(n-1) || gagnantRapide(n-2) || gagnantRapide(n-3);
		}
		return mem[n];
	}
	
	
	public static void main(String[] args)
	{
		JN a = new JN();
		AB b = new AB();
		
		System.out.println(gagnant(15));
		System.out.println(gagnantRapide(15));
	}
}