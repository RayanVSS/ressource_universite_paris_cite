public class Partiel2011
{
	public static void main(String[] args)
	{
		int ic = 0;
		while (true)
		{
			switch(ic++)
			{
				case 0: mem[0] = 1; break;
				case 1: mem[1] = 1; break;
				case 2: mem[20] = 2; break;
				case 3: 
				if (mem[20] >= 20)
				{
					ic += 3;
				}
				break;
				case 4: mem[mem[20]] = 2* mem[mem[20]-1] + mem[mem[20]-2]; break;
				case 5: mem[20]++;
				case 6: ic -= 4;
				case 7: System.out.println("Nombre(19) =" + mem[20]);
				case 8: System.exit(0);
			}
		}
	}
}