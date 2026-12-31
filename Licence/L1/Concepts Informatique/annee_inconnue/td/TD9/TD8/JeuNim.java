public class JeuNim{
	static boolean[] mem;
    static boolean[] flag;
	
	
	public static void printL(boolean[] l)
	{
		System.out.print("{ ");
		for(int i = 0; i < l.length; i++)
		{
			System.out.print(l[i] + " ");
		}
		System.out.println("}");
	}

    public static boolean gagnantM(int n) 
	{
        mem = new boolean[n];
        flag = new boolean[n];
        return gagnant(n);
    }

    public static boolean gagnant(int n)
	{
		System.out.println("n = " + n);
		printL(mem);
		printL(flag);
        if (!flag[n - 1])
		{
            if (n == 1) 
			{
                mem[n - 1] = false;
                flag[n - 1] = true;
            } 
			else if (n == 2 || n == 3) 
			{
                mem[n - 1] = true;
                flag[n - 1] = true;
            } 
			else 
			{
                mem[n - 1] = !gagnant(n - 1) || !gagnant(n - 2) || gagnant(n - 3);
                flag[n - 1] = true;
            }
        }

        return mem[n - 1];
    }
	
	
	
	
	public static void main(String[] args)
	{
		System.out.println(gagnantM(10));
	}

}