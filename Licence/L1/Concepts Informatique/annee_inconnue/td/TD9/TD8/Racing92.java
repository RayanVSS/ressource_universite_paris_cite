public class Racing92
{
	static int[] mem;
	static boolean[] flag;
	
	public static void printL(int[] l)
	{
		System.out.print("{ ");
		for(int i = 0; i < l.length; i++)
		{
			System.out.print(l[i] + " ");
		}
		System.out.println("}");
	}
	
	static int E(int n)
	{
		//System.out.println(n);
		if(n < 1)
		{
			//System.out.println("return 0");
			return 0;
		}
		else if(n == 1)
		{
			//System.out.println("return 2");
			return 2;
		}
		else if(n == 2)
		{
			//System.out.println("return 4");
			return 4;
		}
		//System.out.println("return final(?)");
		return E(n-1) + E(n-2);
	}
	
	static int VED(int n)
	{
		mem = new int[n];
		flag = new boolean[n];
		return VE(n);
	}
	
	static int VE(int n)
	{
		if(n > 0)
		{
			if(!flag[n-1])
			{
				if(n == 1)
				{
					mem[n-1] = 2;
					flag[n-1] = true;
					return 2;
				}
				if(n == 2)
				{
					mem[n-1] = 4;
					flag[n-1] = true;
					return 4;
				}
				mem[n-1] = VE(n-1) + VE(n-2) + VE(n-3);
				flag[n-1] = true;
			}
			return mem[n-1];
		}
		else
		{
			return 0;
		}
	}
	
	
	public static void main(String[] args)
	{
		/*
		for(int i = 0; i < 10; i++)
		{
			System.out.println(E(i));
		}
		*/
		//System.out.println(E(10));
		System.out.println(VED(10));
		printL(mem);
	}
}