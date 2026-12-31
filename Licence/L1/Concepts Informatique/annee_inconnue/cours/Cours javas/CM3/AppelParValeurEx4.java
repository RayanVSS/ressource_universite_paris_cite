/* Visualisez l'exécution du code ci-dessous sur
 * https://pythontutor.com/visualize.html#mode=display 
 */

public class AppelParValeurEx2 {
  
    private static class Chat{
      String nom;
          
      public Chat(String nom){
        this.nom = nom;
      }
          
      public static void foo(Chat n){
        if (n.nom.equals("Neko")) {
          System.out.println("C'est Neko!!!");
        }
        n.nom = "Simba";
        System.out.println("dans foo, le nom de c est mis à jour: " + n.nom);
        n = new Chat("Pilou");
        System.out.println("dans foo, le nom de c est mis à jour: " + n.nom);
        
      }
    }
    
    public static void main(String[] args) {
      Chat n = new Chat("Neko");
      Chat m = n;
      System.out.println("dans main, le nom de n est " + n.nom);
      Chat.foo(n);
      System.out.println("dans main, apres foo, le nom de n est " + n.nom); 
      System.out.println(m==n);
    }
}
