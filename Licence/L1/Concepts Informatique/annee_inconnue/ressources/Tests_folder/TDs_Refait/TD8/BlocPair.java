public class BlocPair extends Bloc
{
	private int arg1;
	private boolean valr;
	
	public BlocPair(int a, int a1)
	{
		super(a);
		arg1 = a1;
	}
	
	public int getA1()
	{
		return arg1;
	}
	
	/*Pas besoin
	public void setA1(int a)
	{
		arg1 = a;
	}
	*/
	
	public boolean getValr()
	{
		return valr;
	}
	
	public void setValr(boolean a)
	{
		valr = a;
	}
}