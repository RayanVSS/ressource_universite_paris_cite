public class CellRob
{
	private Robot rob;
	private CellRob suiv;
	private CellRob prec;
	
	public CellRob(Robot r)
	{
		rob = r;
	}
	
	public Robot getRobot()
	{
		return rob;
	}
	
	public CellRob getSuiv()
	{
		return suiv;
	}
	
	public void setSuiv(CellRob cr)
	{
		suiv = cr;
	}
	
	public CellRob getPrec()
	{
		return prec;
	}
	
	public void setPrec(CellRob cr)
	{
		prec = cr;
	}
}