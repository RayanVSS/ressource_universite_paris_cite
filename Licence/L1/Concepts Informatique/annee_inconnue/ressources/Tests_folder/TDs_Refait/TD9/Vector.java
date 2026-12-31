public class Vector
{
	int[] val = new int[2];
	
	public Vector(int a, int b)
	{
		val[0] = a;
		val[1] = b;
	}
	
	public Vector move(int[] pos)
	{
		return new Vector(val[0] + pos[0], val[1] + pos[1]);
	}
	
	public int[] tointt()
	{
		return new int[] { val[0], val[1] };
	}
	
	public String toString()
	{
		return "(" + val[0] + ", " + val[1] + ")";
	}
}