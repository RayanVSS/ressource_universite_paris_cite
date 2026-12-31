public class BlocH extends Bloc
{
	private int argument1, argument2;// n, m
	private int var1, var2;
	private int val_retour;
	public BlocH(int adr, int a1, int a2)
	{
		super(adr);
		argument1 = a1;
		argument2 = a2;
		var1 = 0; var2 = 0;
	}
	
	public int getA1()
	{
		return argument1;
	}
	
	public void setA1(int n)
	{
		argument1 = n;
	}
	
	public int getA2()
	{
		return argument2;
	}
	
	public void setA2(int n)
	{
		argument2 = n;
	}
	
	public int getV1()
	{
		return var1;
	}
	
	public void setV1(int n)
	{
		var1 = n;
	}
	
	public int getV2()
	{
		return var2;
	}
	
	public void setV2(int n)
	{
		var2 = n;
	}
	
	public int getValRetour()
	{
		return val_retour;
	}
	
	public void setValRetour(int n)
	{
		val_retour = n;
	}
}