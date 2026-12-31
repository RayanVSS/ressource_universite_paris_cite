import java.util.Stack;
public class BruhTraduit
{
	static int ic = 0;
	static int[] mem = new int[10000];
	static Stack<Bloc> p = new Stack<Bloc>();
	
	public static void main(String[] args)
	{
		mem[0] = 2;
		mem[1] = 1;
		while(true)
		{
			switch(ic)
			{
				// main
				case 0: mem[2] = 300; ic++; break; // allouer memoire pour tab t
				case 1: mem[mem[2]] = 2; ic++; break;
				case 2: mem[mem[2] + 1] = 3; ic++; break;
				case 3: mem[mem[2] + 2] = 3; ic++; break;
				case 4: mem[mem[2] + 3] = 4; ic++; break;
				case 5: mem[3] = 0; ic++; break;
				case 6: 
				if(!(mem[3] < 4))
				{
					ic += 5;
				} 
				else
				{
					ic++;
				} break;
				case 7: p.push(new BlocF(ic + 1, mem[mem[mem[2] + mem[3]]])); ic = 100; break;
				case 8: p.pop(); ic++; break;
				case 9: mem[3]++; ic++; break;
				case 10: ic -= 4; break;
				case 11: p.push(new BlocG(ic + 1, 1, 6)); ic = 200; break;
				case 12: System.out.println(((BlocR)p.peek()).getVal()); p.pop(); ic++; break;
				case 13: System.exit(0);
				
				
				// f
				case 100: ((BlocF) p.peek()).setVar1(0); ic++; break;
				case 101: 
				if(!(((BlocF) p.peek()).getArg1() % 2 == 0))
				{
					ic += 4;
				}
				else
				{
					ic++;
				} break;
				case 102: mem[0] = 3 * mem[0]; ic++; break;
				case 103: mem[1] = 2 * mem[1]; ic++; break;
				case 104: ic += 4; break;
				case 105: ((BlocF) p.peek()).setVar1(mem[0]); ic++; break;
				case 106: mem[0] = mem[1]; ic++; break;
				case 107: mem[1] = ((BlocF) p.peek()).getVar1(); ic++; break;
				case 108: ic = p.peek().getAdresse(); break;
				
				
				// g
				case 200: ((BlocR) p.peek()).setVal((((BlocG)p.peek()).getArg1()) * mem[0] + (((BlocG)p.peek()).getArg2()) * mem[1]); ic++; break;
				case 201: ic = p.peek().getAdresse(); break;
			}
		}
	}
}