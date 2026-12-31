public class GH {
	public static int h(int n, int m) 
	{
		System.out.println(g(m) + "h(" + n + ", " + m + ")");//ic = 100 appel de g
		// ic = 101 retour de g
		// ic = 102 System.out.println()
		if(n <= 1) // ic = 103 saut conditionnel
		{
			return m;// ic = 104
		}
		if(n % 2 == 0) // ic = 105 saut conditionnel
		{
			return n + h(n - 2, m + 1) + h(n - 1, m + 1);// ic = 106, 107, 108, 109, 110 appel des h(2 fois), retour des h(2 fois) et maj de val de retour
		}
		return n + h(n - 1, m + 1);// ic = 111, 112, 113 appel de h et maj de val de retour
	}// ic = 114 sortie de h

	public static String g(int u) 
	{
		String res = " ";// ic = 200 maj de val de var1
		for(int i = 0; i < u; i ++) // ic = 201 production de i, ic = 202 saut conditionnel
		{
			res += "- ";// ic = 203 maj de val de var1
		}// ic = 204 maj de val de i, saut inconditionnel
		return res;// ic = 205 maj de val de retour
	}// ic = 206 sortie de g

	public static void main(String [] args) 
	{
		System.out.println(h(5, 0));//ic = 0 appel de h
		// ic = 1 retour de h
	}// exit(0)
}