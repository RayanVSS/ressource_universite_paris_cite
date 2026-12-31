import java.util.Stack;

public class GH_Traduction
{
	static int ic = 0;
	static int[] memi = new int[10000];
	static String[] mems = new String[10000];
	static Stack<Bloc> p = new Stack<Bloc>();
	
	public static void main(String[] args)
	{
		while(true)
		{
			switch(ic)
			{
				case 0: p.push(new BlocH(ic + 1, 5, 0)); ic = 100; break;
				case 1: System.out.println(((BlocH)p.pop()).getValRetour()); ic++; break;
				case 2: System.exit(0);
				
				
				// H
				// System.out.println(g(m) + "h(" + n + ", " + m + ")");
				case 100: p.push(new BlocG( ic + 1, ((BlocH)p.peek()).getA2() )); ic = 200; break;// new BlocG( ((BlocH)p.peek()).getA2() )
				case 101: mems[100] = ((BlocG)p.pop()).getValRetour(); ic++; break;
				case 102: System.out.println(mems[100] + "h(" + ((BlocH)p.peek()).getA1() + ", " + ((BlocH)p.peek()).getA2() + ")"); ic++; break;
				
				// if(n <= 1)
				case 103: if(((BlocH)p.peek()).getA1() <= 1){ ic++; } else{ ic = 105; } break;
				
				// return m;
				case 104: ((BlocH)p.peek()).setValRetour( ((BlocH)p.peek()).getA2() ); ic = 114; break;
				
				// if(n % 2 == 0)
				case 105: if(((BlocH)p.peek()).getA1() % 2 == 0){ ic++; } else{ ic = 111; } break;
				
				// return n + h(n - 2, m + 1) + h(n - 1, m + 1);
				case 106: p.push(new BlocH( ic + 1, ((BlocH)p.peek()).getA1()-2, ((BlocH)p.peek()).getA2()+1 )); ic = 100; break;
				case 107: memi[0] = ((BlocH)p.pop()).getValRetour(); ((BlocH)p.peek()).setV1(memi[0]); ic++; break;
				case 108: p.push(new BlocH( ic + 1, ((BlocH)p.peek()).getA1()-1, ((BlocH)p.peek()).getA2()+1 )); ic = 100; break;
				case 109: memi[0] = ((BlocH)p.pop()).getValRetour(); ((BlocH)p.peek()).setV2(memi[0]); ic++; break;
				case 110: ((BlocH)p.peek()).setValRetour( ((BlocH)p.peek()).getA1() + ((BlocH)p.peek()).getV1() + ((BlocH)p.peek()).getV2() ); ic = 114; break;
				
				// return n + h(n - 1, m + 1);
				case 111: p.push(new BlocH( ic + 1, ((BlocH)p.peek()).getA1()-1, ((BlocH)p.peek()).getA2()+1 )); ic = 100; break;
				case 112: memi[0] = ((BlocH)p.pop()).getValRetour(); ((BlocH)p.peek()).setV1(memi[0]); ic++; break;
				case 113: ((BlocH)p.peek()).setValRetour( ((BlocH)p.peek()).getA1() + memi[0] ); ic = 114; break;
				
				// sortie de H
				case 114: ic = ((BlocH)p.peek()).getAdresse(); break;
				
				
				// G
				case 200: ((BlocG)p.peek()).setV1(" "); ic++; break; // res
				
				case 201: ((BlocG)p.peek()).setV2(0); ic++; break;// i
				case 202: if( ((BlocG)p.peek()).getV2() < ((BlocG)p.peek()).getA1() ){ ic++; } else{ ic = 205; } break;
				
				case 203: ((BlocG)p.peek()).setV1( ((BlocG)p.peek()).getV1() + "- " ); ic++; break;// res += "- ";
				
				case 204: ((BlocG)p.peek()).setV2( ((BlocG)p.peek()).getV2() + 1 ); ic = 202; break;// i++
				
				case 205: ((BlocG)p.peek()).setValRetour( ((BlocG)p.peek()).getV1() ); ic++; break;
				
				case 206: ic = ((BlocG)p.peek()).getAdresse(); break;
			}
		}
	}
}