class Deneme{
	
	static void af(long[] l)
	{
		System.out.print("{ ");
		for(int i = 0; i < l.length; i++)
		{
			System.out.print(l[i] + " ");
		}
		System.out.println("}");
	}
	
	static long[] mem;
	public static long fiboMemoisee(int n) 
	{
		mem = new long[n+1];
		return fiboAux(n);
	}
	public static long fiboAux(int n) 
	{
		if (mem[n] == 0) 
		{
			if (n == 0 || n == 1) 
			{
				mem[n] = 1;
			} else 
			{
				mem[n] = fiboAux(n-1) + fiboAux(n-2);
			}
		}
		return mem[n];
	}
	
	public static void main(String[] args)
	{
		System.out.println(fiboMemoisee(20));
		af(mem);
	}
}