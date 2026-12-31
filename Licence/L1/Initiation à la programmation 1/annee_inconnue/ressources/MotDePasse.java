public class MotDePasse {

  public static void main(String[] args) {

    System.out.println("Bonjour");

    mdp("test");
    mdp("testtes1t");
    mdp("tesTtes1t");
    mdp("tesT%tes1t");
  }

  public static boolean mdp(String s) {

    // Tester si la longeur est bonne
    if (s.length() < 8) { // trop court
      System.out.println("Mot de passe trop court.");
      return false; // on peut arreter l'execution
    }

    // Longeur ok, on continue
    // Tester si on trouve min, maj et chiffre
    boolean min = false;
    boolean maj = false;
    boolean chiffre = false;
    // Parcourir la chaine de charactères
    for (int i = 0; i < s.length(); i++) {
      if ('a' <= s.charAt(i) && s.charAt(i) <= 'z') { // minsucule trouvé
        min = true;
      }
      if ('A' <= s.charAt(i) && s.charAt(i) <= 'Z') { // majuscule trouvé
        maj = true;
      }
      if ('0' <= s.charAt(i) && s.charAt(i) <= '9') { // chiffre trouvé
        chiffre = true;
      }
    }

    if (!(min && maj && chiffre)) { // il manque min, maj ou ciffre
      System.out.println("Mot de passe doit avoir min, maj et chiffre.");
      return false; // on peut arreter l'execution
    }

    // Min, maj et chiffre ok, on continue
    // Tester si on trouve un char special
    boolean special = false;
    if (chercherChar(s, '@') || chercherChar(s, '#') || chercherChar(s, '$') || chercherChar(s, '%')
        || chercherChar(s, '?') || chercherChar(s, '!')) {
      special = true;
    }

    if (!special) {
      System.out.println("Mot de passe doit avoir un char special.");
      return false; // on peut arreter l'execution
    }

    // Tous ok, mdp est bon
    System.out.println("Mot de passe ok.");
    return true;

  }

  // Fonction auxiliaire pour trouver le char c dans le string s
  public static boolean chercherChar(String s, char c) {
    for (int i = 0; i < s.length(); i++) {
      if (s.charAt(i) == c) {
        return true;
      }
    }
    return false;
  }

}