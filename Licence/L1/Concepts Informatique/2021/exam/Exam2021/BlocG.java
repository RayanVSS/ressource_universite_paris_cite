public class BlocG extends Bloc
{
	private int argument1, argument2;// u
	private String variable1;//res
	private int variable2;// i
	private String val_retour;
	public BlocG(int adr, int a1)
	{
		super(adr);
		argument1 = a1;
	}
	
	public int getA1()
	{
		return argument1;
	}
	
	public void setA1(int n)
	{
		argument1 = n;
	}
	
	public String getV1()
	{
		return variable1;
	}
	
	public void setV1(String n)
	{
		variable1 = n;
	}
	
	public int getV2()
	{
		return variable2;
	}
	
	public void setV2(int n)
	{
		variable2 = n;
	}
	
	public String getValRetour()
	{
		return val_retour;
	}
	
	public void setValRetour(String n)
	{
		val_retour = n;
	}
}