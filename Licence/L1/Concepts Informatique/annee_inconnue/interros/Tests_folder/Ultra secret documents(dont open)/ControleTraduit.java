import java.util.Stack;

public class ControleTraduit {
	static int ic = 0;
	static int[] mem = new int[10];

	public static void main(String[] args) {
		Stack<Bloc> p = new Stack<Bloc>();
		while (true) {
			switch (ic) {
				case 0: mem[0] = 5; ic++; break;
				case 1: mem[1] = 0; ic++; break;
				case 2: if (mem[1] >= mem[0]) ic = 7; else ic++; break;
				case 3: p.push(new Bloc(4, mem[1], mem[1])); ic = 100; break;
				case 4: p.pop(); ic++; break;
				case 5: mem[1]++; ic++; break;
				case 6: ic = 2; break;
				case 7: System.exit(0);

				case 100: if (p.peek().getArg1() % 2 != 0) ic = 102; else ic++; break;
				case 101: System.out.println(p.peek().getArg2()); ic = 104; break;
				case 102: p.push(new Bloc(103, p.peek().getArg1()+1, -p.peek().getArg2())); ic = 100; break;
				case 103: p.pop(); ic++; break;
				case 104: ic = p.peek().getAdr(); break;
			}
		}
	}
}
