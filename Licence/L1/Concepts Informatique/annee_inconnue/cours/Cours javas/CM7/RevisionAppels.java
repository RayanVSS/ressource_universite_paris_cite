public class RevisionAppels {
  static int appelsF = 0;     // ic = 0, m.a.j. de mem[0]
  
  public static int f (int x) {
    appelsF++;                        // ic = 100
    System.out.println("f("+ x+")");  // ic = 101 affichage
    if (x < 10) {                     // ic = 102 saut conditionnel
      x--;                            // ic = 103 m.a.j de l'argument de f
    }
    return x;                         // ic = 104 m.a.j de valeur de retour
  }                                   // ic = 105 sortie de la fonction
  
  public static int g(int x, int y) {
    System.out.println("g("+ x+","+y +")");  // ic = 200  
    for(int j = 0; j < y; j++) {             // ic = 201 initialisation de la variable locale de g
                                             // ic = 202 saut conditionnel
                                             // ic = 205 m.a.j de la variable locale de g
      x += f(x);                             // ic = 203 appel a f
                                             // ic = 204 retour et m.a.j de l'argument de g
    }                                        // ic = 206 saut inconditionnel
    return x;                                // ic = 207 m.a.j de la valeur de retour
                                             // ic = 208 sortie du program
  }
  
  public static void main(String[] args) {
    int n = 2;                     // ic = 1 m.a.j de mem[1]
    int m = 3;                     // ic = 2 m.a.j. de mem[2]
    System.out.println(g(n,m));    // ic = 3 appel a g;
                                   // ic = 4 retour et affichage 
    System.out.println(appelsF);   // ic = 5 affichage 
  }                                // ic = 6 sortie du program
}
