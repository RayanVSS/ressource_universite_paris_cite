/* Visualisez l'exécution du code ci-dessous sur
 * https://pythontutor.com/visualize.html#mode=display 
 */

import java.util.Arrays;

public class AppelParValeurEx4 {

    public static void foo(int [] t) {
      for(int i = 0; i < t.length; i++) {
        t[i] *= 2;
      }
      System.out.println(t);
    }
        

    public static void main(String[] args) {
      int [] v = {1,2,3};
      foo(v);
      System.out.println(v);
      System.out.println(Arrays.toString(v));

    }
}
