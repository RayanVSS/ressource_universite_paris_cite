import java.util.*;

public class RevisionAppelsTrad {
  static Stack<Bloc> p = new Stack<Bloc>(); 
  static int ic = 0;
  static int[] mem = new int[1000];
  
  public static void main(String[] args) {
   while(true) {
     //System.out.println(ic);
     switch(ic) {
     case 0:       
       mem[0] = 0; ic++; break;
     case 1:
       mem[1] = 2; ic++; break;
     case 2:
       mem[2] = 3; ic++; break;
     case 3:
       p.push(new BlocG(ic+1,mem[1],mem[2])); ic = 200; 
       //System.out.println("bloc d'activation empilé pour g, avec arguments " + mem[1] +"et "+ mem[2]);
       break;

     case 4:
       System.out.println(((BlocR)p.pop()).getVal()); ic++; break;
     case 5:
       System.out.println(mem[0]); ic++; break;
     case 6:
       System.exit(0);


     case 100:
       mem[0]++; ic++; break;
     case 101:
       System.out.println("f(" + ((BlocF)p.peek()).getArg1()  + ")"); ic++; break;
     case 102:
       if (((BlocF)p.peek()).getArg1() < 10) {
         ic++;
       } else {
         ic+=2;
       }
       break;
     case 103:
       //((BlocF)p.peek()).getArg1()--; // Erreur classique !!!
       ((BlocF)p.peek()).setArg1(((BlocF)p.peek()).getArg1()-1); ic++; break;
     case 104:
       ((BlocF)p.peek()).setVal(((BlocF)p.peek()).getArg1()); ic++; break;
     case 105:
       ic = p.peek().getAdr(); break;
       
     case 200:
       System.out.println("g("+ ((BlocG)p.peek()).getArg1() +","+ ((BlocG)p.peek()).getArg2() +")");
       ic++; break;
     case 201:  
       ((BlocG)p.peek()).setVar(0); ic++; break;
     case 202:
       if( ((BlocG)p.peek()).getVar() < ((BlocG)p.peek()).getArg2()) {
         ic++;
       } else {
         ic += 5;
       }
       break;
     case 203:
       System.out.println("bloc d'activation empilé pour f, avec l'argument " + ((BlocG)p.peek()).getArg1());
       p.push(new BlocF(ic+1, ((BlocG)p.peek()).getArg1())); ic = 100; 
       break;
     case 204:
       int x = ((BlocR)p.pop()).getVal();
       ((BlocG)p.peek()).setArg1(((BlocG)p.peek()).getArg1() + x);
       ic++; break;
     case 205:
       ((BlocG)p.peek()).setVar(((BlocG)p.peek()).getVar() + 1); ic++; break;
     case 206:
       ic -= 4; break;
     case 207:
       ((BlocG)p.peek()).setVal(((BlocG)p.peek()).getArg1()); ic++; break;
     case 208:
       ic = p.peek().getAdr();
       break;
     } 
   }
  }
  
}

class Bloc {
  private int adresseDeRetour;
  
  public Bloc(int adr) {
    this.adresseDeRetour = adr;
  }

  public int getAdr() {
    return this.adresseDeRetour;
  }
}

class BlocR extends Bloc {
    private int valeurDeRetour;
    
    public BlocR(int adr) {
      super(adr);
    }
    
    public int getVal() {
      return this.valeurDeRetour;
    }
    
    public void setVal(int val) {
      this.valeurDeRetour=val;
    }
}

class BlocF extends BlocR{
    private int argument1;

    public BlocF(int adr, int arg1) {
        super(adr);
        this.argument1 = arg1;
    }

    public int getArg1() {
        return this.argument1;
    }

    public void setArg1(int arg) {
        this.argument1 = arg;
    }
}



class BlocG extends BlocF{
  private int argument2;
  private int variable;
  
  public BlocG(int adr, int arg1, int arg2) {
    super(adr, arg1);
    this.argument2 = arg2;
  }
  
  public int getArg2() {
    return this.argument2;
  }
  
  public int getVar() {
    return this.variable;
  }
  
  public void setArg2(int arg2) {
    this.argument2 = arg2;
  }
  
  public void setVar(int var) {
    this.variable = var;
  }
}
