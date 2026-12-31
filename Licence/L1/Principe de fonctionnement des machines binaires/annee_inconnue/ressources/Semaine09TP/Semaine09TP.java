public class Semaine09TP {

	public static int bitAt11(int n, int k)
	{
		for(int i = 0; i < k; i++)
		{
			n /=2;
		}
		return n%2;
	}

	public static int bitAt12(int n, int k)
	{
		return n>>k&1;//(n>>k)%2
	}

	public static int bitAt21(int n, int k)
	{
		int m = 0; 
		int b;
		for(int i = 0; i < 32; i++)
		{
			b = n%2;
			if(i == k)
			{
				b = 1;
			}
			m = m + (1<<i) * b;
			n = n/2;
		}
		return m;
	}

	public static int bitAt22(int n, int k)
	{
		
		return bitAt12(n, k)==1 ? n : n + (1<<k);
	}

	public static int bitAt31(int n, int k)
	{
		int m = 0; 
		int b;
		for(int i = 0; i < 32; i++)
		{
			b = n%2;
			if(i == k)
			{
				b = 0;
			}
			m = m + (1<<i) * b;
			n = n/2;
		}
		return m;
	}

	public static int bitAt32(int n, int k)
	{
		
		return bitAt12(n, k)==1 ? n - (1<<k) : n ;
	}


	public static int bitAt41(int n)
	{
		int m = 0; 
		int b;
		boolean flag = false;
		for(int i = 0; i < 32; i++)
		{
			b = n%2;

			if(!flag && b == 1)
			{
				b = 0;
				flag = true;
			}
			m = m + (1<<i) * b;
			n = n/2;
		}
		return m;
	}

	public static int bitAt42(int n)
	{
		
		return 0;
	}

	public static int bitAt51(int n)
	{
		int m = 0; 
		int b;
		boolean flag = false;
		for(int i = 0; i < 32; i++)
		{
			b = n%2;

			if(!flag && b == 0)
			{
				b = 1;
				flag = true;
			}
			m = m + (1<<i) * b;
			n = n/2;
		}
		return m;
	}

	public static int bitAt52(int n)
	{
		
		return 0;
	}


	public static void main(String []args)
	{
		System.out.println(bitAt11(5, 2));
		System.out.println(bitAt12(5, 2));

		System.out.println(bitAt21(5, 1));
		System.out.println(bitAt21(5, 2));
		System.out.println(bitAt22(5, 1));

		System.out.println(bitAt31(5, 1));
		System.out.println(bitAt31(5, 2));
		System.out.println(bitAt32(5, 1));

		System.out.println(bitAt41(5));
		System.out.println(bitAt41(5));
		System.out.println(bitAt42(5));

		System.out.println(bitAt51(5));
		System.out.println(bitAt51(5));
		System.out.println(bitAt52(5));
		
		
	}
}