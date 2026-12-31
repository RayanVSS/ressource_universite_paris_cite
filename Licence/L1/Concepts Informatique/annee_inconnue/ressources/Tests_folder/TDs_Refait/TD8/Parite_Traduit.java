import java.util.Stack;

public class Parite_Traduit
{
	static int ic = 0;
	static boolean[] memb = new boolean[10000];
	static Stack<Bloc> p = new Stack<Bloc>();
	
	public static void main(String[] args)
	{
		while(true)
		{
			switch(ic)
			{
				case 0: p.push(new BlocPair(ic + 1, 5)); ic = 100; break;
				case 1: System.out.println( ((BlocPair)p.pop()).getValr() ); ic++; break;
				case 2: p.push(new BlocPair(ic + 1, 5)); ic = 200; break;
				case 3: System.out.println( ((BlocPair)p.pop()).getValr() ); ic++; break;
				case 4: System.exit(0);
				
				
				// Pair
				case 100: 
				if( ((BlocPair)p.peek()).getA1() == 0 )// if n == 0
				{
					ic++;
				}
				else
				{
					ic += 2;
				} break;
				case 101: ((BlocPair)p.peek()).setValr(true); ic = 104; break;
				
				
				case 102: p.push(new BlocPair(ic + 1, ((BlocPair)p.peek()).getA1() - 1 )); ic = 200; break;
				case 103: 
				memb[0] = ((BlocPair)p.pop()).getValr(); 
				((BlocPair)p.peek()).setValr(memb[0]); 
				ic = 104; break;
				
				
				case 104: ic = ((BlocPair)p.peek()).getAdr(); break;
				
				
				// Impair
				case 200: 
				if( ((BlocPair)p.peek()).getA1() == 0 )// if n == 0
				{
					ic++;
				}
				else
				{
					ic += 2;
				} break;
				case 201: ((BlocPair)p.peek()).setValr(false); ic = 204; break;
				
				
				case 202: p.push(new BlocPair(ic + 1, ((BlocPair)p.peek()).getA1() - 1 )); ic = 100; break;
				case 203: 
				memb[1] = ((BlocPair)p.pop()).getValr(); 
				((BlocPair)p.peek()).setValr(memb[1]); 
				ic = 204; break;
				
				
				case 204: ic = ((BlocPair)p.peek()).getAdr(); break;
			}
		}
	}
}