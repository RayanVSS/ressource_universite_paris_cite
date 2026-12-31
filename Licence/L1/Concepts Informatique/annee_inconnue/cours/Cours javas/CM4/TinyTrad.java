import java.util.Stack;
	
public class TinyTrad {
    public static void main(String[] args) {
	int ic = 0;                       //compteur inst
	//int[] mem = new int[100000];    //pas utilisée
	Stack<Integer> p = new Stack<Integer>();
	
	while(true)
	    switch(ic){
	    case 0: p.push(ic + 1); ic = 500; break;
		//@retour=1 sur la pile + saut inconditionnel vers 500
	    case 1: p.pop(); ic++; break;
	    case 2: p.push(ic + 1); ic = 700; break;
	    case 3: p.pop(); ic++; break;
	    case 4: System.exit(0);	
		
		//...
		
	    case 500: System.out.println("Hello from f"); ic++; break;
	    case 501: ic = p.peek(); break;


	    case 700: p.push(ic+1); ic = 500; break;
	    case 701: p.pop(); ic++; break;
	    case 702: System.out.println("Hello from g"); ic++; break;
	    case 703: ic = p.peek(); break;	
	    }
    }	
}

