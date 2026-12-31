import java.util.*;

class AppelEFTraduit{
    static Stack<Bloc> p=new Stack<Bloc>();
    /* Dans la pile d'exécution, nous aurons des blocs d'activation correspondant
     * aux appels de la fonction f et de la fonction e. Nous ne pouvons utiliser 
     * ni Stack<BlocF> ni Stack<BlocE>. Bloc est un bloc d'activation minimal 
     * dont BlocF et BlocG sont tous deux des sous-types. 
     */
    static int[] mem=new int[100];
    static int ic=1;
    public static void main(String[] args){
        while(true){
            switch(ic){
	    case 1:
		p.push(new BlocF(ic+1, 5)); //BlocF est un sous-type de Bloc, donc cela est autorisé.
		ic = 100; break;
	    case 2:
		System.out.println("f(5) = " + ((BlocR)p.pop()).getVal());
                  /* p.pop() est un objet de type Bloc. On doit appliquer 
		   * l'opérateur downcast (BlocR) afin d'utiliser la méthode
 		   * getVal()
		   */
		ic++;
		break;
	    case 3:
		p.push(new BlocE(ic+1, 4, 3));
		ic = 200;
		break;
	    case 4:
		System.out.println("e(4,3) = " + ((BlocR)p.pop()).getVal());
		ic++;
		break;
	    case 5:
		System.exit(0);
		
	    case 100:
		((BlocF)p.peek()).setVar1(1); // traduction de i = 1
                  /* p.peek() est un objet de type Bloc. On doit appliquer 
		   * l'opérateur downcast (BlocF) afin d'utiliser les méthodes 
 		   * de la classe BlocF.
		   */
		ic++;
		break;
            case 101:
		((BlocF)p.peek()).setVar2(1); // traduction de r = 1
		ic++;
		break;
	    case 102:
                   /* on récupère les valeurs de i et n à l'aide des méthodes
                    * getVar1(), respectivement getArg1()
		    */
		if ( ((BlocF)p.peek()).getVar1() > ((BlocF)p.peek()).getArg1()) {
		    ic += 4;                             // le saut conditionnel
		} else {
		    ic++;
		}
		break;
	    case 103:   
                /* traduction de r = r * i
 	         * on utilise la méthode setVar2(int var) pour modifier la 
                 * valeur de la seconde variable (r)
                 * on récupère la valeur de la deuxième variable avec getVar2()
	         * et on la multiplie par 
		 * la valeur de la première variable récupérée avec getVar1()
                 */
		((BlocF)p.peek()).setVar2(                             
					  ((BlocF)p.peek()).getVar2()  
					  *	                        
					  ((BlocF)p.peek()).getVar1()   
					  ); 
		ic++;
		break;
	    case 104:
		((BlocF)p.peek()).setVar1(
					  ((BlocF)p.peek()).getVar1() + 1
					  );
		ic++;
		break;
	    case 105:
		ic -= 3; break;   //le saut inconditionnel à la fin de la boucle while.                                       
            case 106:
		/*  on traduit le return en utilisant la méthode setVal(int n)
		 *  on récupère la valeur de la deuxième variable avec getVar2()
		 */
		((BlocR)p.peek()).setVal(                             
					 ((BlocF)p.peek()).getVar2()  
					 );
		ic++; break;
	    case 107:
		ic = p.peek().getAdr(); // pas besoin de downcast ici, 
					// la classe Bloc contient déjà la méthode getAdr().
		break;
		
	    case 200:
		((BlocE)p.peek()).setVar1(1);
		ic++;
		break;
	    case 201:
		if ( ((BlocE)p.peek()).getArg2() <= 0 ) {
		    ic += 4;
		} else {
		    ic++;
		} break;
	    case 202:
		((BlocE)p.peek()).setVar1(
					  ((BlocE)p.peek()).getVar1() *
					  ((BlocE)p.peek()).getArg1()
					  ); // traduction de r = r * n
		ic++;
		break;
	    case 203:
		((BlocE)p.peek()).setArg2(
					  ((BlocE)p.peek()).getArg2() - 1
					  );
		ic++;
		break;
	    case 204:
		ic -= 3; break;
	    case 205:
		((BlocE)p.peek()).setVal(
					 ((BlocE)p.peek()).getVar1()
					 );
		ic++; break;
	    case 206:
		ic = p.peek().getAdr(); break;
            }
        }
    }
}

class Bloc {
    //bloc générique
    private int adresseDeRetour;
    
    //constructeurs
    public Bloc(int n) {
        this.adresseDeRetour=n;
    }
    
    //accesseurs
    public int getAdr() {
        return this.adresseDeRetour;
    }
}


class BlocR extends Bloc {
    //bloc pour fonction avec valeur de retour
    private int valeurDeRetour;
    
    //constructeurs -- utilise par le code appelant
    public BlocR(int n) {
        super(n);
    }
    
    //accesseurs
    public int getVal() {
        return this.valeurDeRetour;
    }
    
    //mutateurs -- utilise par le code apple
    public void setVal(int n) {
        this.valeurDeRetour=n;
    }
    
    //affichage
    public String toString() {
        return "{"+getAdr()+","+valeurDeRetour+"}";//...
    }
}

class BlocE extends BlocR {
    //bloc spécifique à la fonction e...
    private int argument1,argument2;
    private int variable1;
    //constructeurs
    public BlocE(int n, int a, int b){
        super(n);
        this.argument1=a;
        this.argument2=b;
    }
    
    //accesseurs
    public int getArg1() {
        return this.argument1;
    }
    
    public int getArg2() {
        return this.argument2;
    }
    public int getVar1() {
        return this.variable1;
    }
    //mutateurs
    public void setArg1(int n) {
        this.argument1=n;
    }
    public void setArg2(int n) {
        this.argument2=n;
    }
    public void setVar1(int n){
        this.variable1=n;
    }
    //affichage
    public String toString() {
        return "E{"+getAdr()+","+getVal()+","+argument1+","+argument2+","+variable1+"}";//...
    }
}

class BlocF extends BlocR {
    //bloc spécifique à la fonction f...
    private int argument1;
    private int variable1,variable2;
    //constructeurs
    public BlocF(int n, int a) {
        super(n);
        this.argument1=a;
    }
    //accesseurs
    public int getArg1() {
        return this.argument1;
    }
    public int getVar1() {
        return this.variable1;
    }
    public int getVar2() {
        return this.variable2;
    }
    //mutateurs
    public void setArg1(int n) {
        this.argument1=n;
    }
    public void setVar1(int n) {
        this.variable1=n;
    }
    public void setVar2(int n) {
        this.variable2=n;
    }
    //affichage
    public String toString() {
        return "F{"+getAdr()+","+getVal()+","+argument1+","+variable1+","+variable2+"}";//...
    }
}

