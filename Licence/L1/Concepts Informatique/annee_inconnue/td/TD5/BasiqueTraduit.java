class BasiqueTraduit
{
	int ic = 0;
	Stack<Block> p = new Stack<Block>();
	while(true)
	{
		switch(ic)
		{
			// main
			case 0: System.out.println("Entree main"); ic++; break;
			case 1: p.push(new Bloc(ic + 1)); ic = 300; break;
			case 2: p.pop(); ic++; break;
			case 3: p.push(new Bloc(ic + 1)); ic = 100; break;
			case 4: p.pop(); ic++; break;
			case 5: System.out.println("Sortie main"); ic++; break;
			case 6: System.exit(0);
			// h
			case 100: System.out.println("Entree h"); ic++; break;
			case 101: p.push(new Bloc(ic + 1)); ic = 200; break;
			case 102: p.pop(); ic++; break;
			case 103: System.out.println("Sortie h"); ic++; break;
			case 104: ic = p.peek().getAdresse(); break;
			// g
			case 200: System.out.println("Entree g"); ic++; break;
			case 201: p.push(); ic = 300; break;
			case 202: p.pop(); ic++; break;
			case 203: System.out.println("Sortie g"); ic++; break;
			case 204: ic = p.peek().getAdresse(); break;
			// f
			case 300: System.out.println("Milieu f"); ic++; break;
			case 301: ic = p.peek().getAdresse(); break;
		}
	}
}