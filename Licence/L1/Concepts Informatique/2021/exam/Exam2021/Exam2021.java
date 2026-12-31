public class Exam2021
{
	static int[] mem;
	
	public static void affichet(int[] t)
	{
		System.out.println("{");
		for(int e : t)
		{
			System.out.print(e + " ");
		}
		System.out.println();
		System.out.println("}");
	}
	
	public static int f(int n)
	{
		if(n == 0)
		{
			System.out.println("n = 0");
			return 1;
		}
		else if(n == 1)
		{
			System.out.println("n = 1");
			return 2;
		}
		else if(n == 2)
		{
			System.out.println("n = 2");
			return 1;
		}
		else
		{
			System.out.println("n = 2 * f(" + n + " - 1) + f(" + n + " - 3)");
			return 2 * f(n-1) + f(n-3);
		}
	}
	
	public static int f_fin(int n)
	{
		mem = new int[n+1];
		return f_term(n+1);
	}
	
	public static int f_term(int n)
	{
		if(mem[n-1] == 0)
		{
			if(n-1 == 0)
			{
				System.out.println("n = 0");
				mem[n-1] = 1;
			}
			else if(n-1 == 1)
			{
				System.out.println("n = 1");
				mem[n-1] = 2;
			}
			else if(n-1 == 2)
			{
				System.out.println("n = 2");
				mem[n-1] = 1;
			}
			else
			{
				System.out.println("n = 2 * f(" + n + " - 1) + f(" + n + " - 3)");
				mem[n-1] = 2 * f_term(n-1) + f_term(n-3);
			}
		}
		return mem[n-1];
	}
	
	public static int f_iter(int n)
	{
		int f0 = 1, f1 = 2, f2 = 1, res = 0;
		int temp, temp2;
		for(int i = 3; i <= n; i++)
		{
			res = 2 * f2 + f0;
			f0 = f1;
			f1 = f2;
			f2 = res;
		}
		return res;
	}
	
	public static void main(String[] args)
	{
		System.out.println(f(8));//25 fois
		
		System.out.println(f_fin(8));//9 fois
		affichet(mem);
		System.out.println(f_iter(8));
	}
}