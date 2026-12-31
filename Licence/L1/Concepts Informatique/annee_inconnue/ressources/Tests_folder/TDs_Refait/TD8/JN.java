public class JN
{	
	static boolean[] mem;
	static boolean[] flag;
	
	public static boolean gagnant(int n)
	{
		System.out.println(n);
		if(n == 0)
		{
			return true;
		}
		if(n == 1)
		{
			return false;
		}
		if(n == 2 || n == 3)
		{
			return true;
		}
		return !gagnant(n-1) || !gagnant(n-2) || gagnant(n-3);
	}
	
	public static boolean gagnantRapideMemo(int n)
	{
		mem = new boolean[n + 1];
		flag = new boolean[n + 1];
		return gagnantRapide(n);
	}
	
	public static boolean gagnantRapide(int n)
	{
		if(!flag[n])
		{
			System.out.println(n);
			if(n == 0)
			{
				flag[n] = true;
				mem[n] = true;
			}
			else if(n == 1)
			{
				flag[n] = true;
				mem[n] = false;
			}
			else if(n == 2 || n == 3)
			{
				flag[n] = true;
				mem[n] = true;
			}
			else
			{
				mem[n] = gagnantRapide(n-1) || gagnantRapide(n-2) || gagnantRapide(n-3);
				flag[n] = true;
			}
		}
		return mem[n];
	}
	
	public static void main(String[] args)
	{
		System.out.println(gagnantRapideMemo(100));
		System.out.println(gagnant(100));
	}
}