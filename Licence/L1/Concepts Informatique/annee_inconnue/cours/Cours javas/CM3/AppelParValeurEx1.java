/* Visualisez l'exécution du code ci-dessous sur
 * https://pythontutor.com/visualize.html#mode=display 
 */

public class AppelParValeurEx1 {
    static int a = 10;
    
    public static void foo(int a) {
      a++;
      System.out.println("dans foo, a = " + a);
    }
    
    public static void main(String[] args) {
      System.out.println("dans main, a = " + a);
      foo(a);
      System.out.println("dans main, apres foo, a = " + a);
    }
}
