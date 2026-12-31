public class Ex1
{
	static int[][] matrix;
	static Vector[] sol;
	static int dimension;
	
	public static void init(int n)
	{
		for(int i = 0; i < n; i++)
		{
			for(int j = 0; j < n; j++)
			{
				matrix = new int[n][n];
				sol = new Vector[n*n];
				Backtrack(new int[] {i, j}, 0);
			}
		}
	}
	
	public static boolean moveLegal(int[] pos, int[] move)
	{
		if(pos[0] + move[0] >= 0 && pos[0] + move[0] < dimension
		&& pos[1] + move[1] >= 0 && pos[1] + move[1] < dimension)
		{
			return true;
		}
		return false;
	}
	
	public static Vector[] possible(int[] pos)
	{
		int[][] moves_possibles = {{1, 2}, {2, 1}, {-1, -2}, {-1, 2}, {1, -2}, {2, -1}, {-2, 1}, {-2, -1}};
		Vector[] res = new Vector[8];
		int comp = 0;
		for(int[] e : moves_possibles)
		{
			if(moveLegal(pos, e))
			{
				res[comp] = new Vector(e[0], e[1]);
				comp++;
			}
		}
		return res;
	}
	
	public static boolean solComplet()
	{
		for(Vector e : sol)
		{
			if(e == null)
			{
				return false;
			}
		}
		return true;
	}
	
	
	public static void Backtrack(int[] pos, int i)
	{
		if(solComplet())
		{
			affiche(sol);
		}
		else
		{
			for(Vector e : possible(pos))
			{
				if(e != null)
				{
					sol[i] = e;
					Backtrack(e.tointt(), i+1);
				}
			}
		}
	}
	
	
	public static void affiche(Vector[] tab)
	{
		System.out.print("{");
		for(Vector e : tab)
		{
			System.out.print(e);
			System.out.print(" ");
		}
		System.out.println("}");
	}
	
	
	public static void main(String[] args)
	{
		dimension = 2;
		init(dimension);
	}
}