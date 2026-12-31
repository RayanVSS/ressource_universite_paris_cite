import java.util.Scanner ;
public class Syracuse
{
	public static void main(String[] args)
	{
		Scanner myInput = new Scanner ( System.in );
		int n;
		System.out.print(" Donnez - moi un nombre entier : ");
		n = myInput.nextInt();
		while (n > 1)
		{
			System.out.println(n);
			if(n % 2 == 0)
			{
				n /= 2;
			}
			else
			{
				n += 1;
			}
		}
		System.out.println(n);
	}
}