public class CarreMagique {

  public static void main(String[] args) {

      int[][] magic = {{2,7,6},{9,5,1},{4,3,8}}; // somme = 15
      int[][] notMagic = {{2,7,7},{9,5,1},{4,3,6}};

      affiche(magic);
      System.out.println(magique(magic)); // true
    
      affiche(notMagic);
      System.out.println(magique(notMagic)); // false
  }

  public static boolean magique(int[][] t) {
    if(!carre(t)) {
      System.out.println("pas carre");
      return false;
    }
    if(!domain(aplatir(t))) {
      System.out.println("pas domain");
      return false;
    }
    if(!different(aplatir(t))){
      System.out.println("pas different");
      return false;
    }
    int bonneSomme = 0;
    // calculer la somme de la premiere ligne
    for (int i = 0; i < t.length; i++) {
      bonneSomme += t[0][i];
    }
    System.out.println("bonne somme : " + bonneSomme);
    // tester si chaque ligne a la bonne somme
    for (int i = 1; i < t.length; i++) { // pour chaque ligne
      int somme = 0;
      for (int j = 0; j < t.length; j++) { // calcule la somme de ligne i
        somme += t[i][j];
      }
      if (somme != bonneSomme) {
        System.out.println("erreur ligne");
        return false;
      }
    }
    // tester si chaque colonne a la bonne somme
    for (int i = 0; i < t.length; i++) { // pour chaque colonne
      int somme = 0;
      for (int j = 0; j < t.length; j++) { // calcule la somme de colonne i
        somme += t[j][i];
      }
      if (somme != bonneSomme) {
        System.out.println("erreur colonne");
        return false;
      }
    }
    // tester si les diagnoles ont la bonne somme
    // diag 1
    int somme = 0;
    for (int i = 0; i < t.length; i++) {
      somme += t[i][i];
    }
    if (somme != bonneSomme) {
      System.out.println("erreur diag 1");
      return false;
    }
    // diag 2
    somme = 0;
    for (int i = 0; i < t.length; i++) {
      // longeur = n
      // i = 0    [0] [n-1]
      // i = 1    [1] [n-1-1]=[1][n-2]
      // i = 2    [2] [n-1-2]=[1][n-3]
      // i = n-1  [n-1][n-1-(n-1)] = [n-1][0]
      somme += t[i][t.length-1-i];
    }
    if (somme != bonneSomme) {
      System.out.println("erreur diag 2");
      return false;
    }
    return true;
  }

  // pour un tableau t de taille n, tester si on a des elements entre 1 et n
  public static boolean domain(int[] t) {
    for (int i = 0; i < t.length; i++) {
      // ni trop grande, ni trop petite
      if (t[i] > t.length || t[i] < 1) {
        return false;
      }
    }
    return true;
  }

  // pour un tableau t de taille n, tester si t contient des elements 1,2,...,n
  public static boolean different(int[] t) {
    int n = t.length;
    // tester pour chaque numero i dans 1,....,n
    boolean dejaVu = false;
    for (int i = 1; i <= n; i++) {
      // parcourir t pour trouver i
      dejaVu = false;
      for (int j = 0; j < t.length; j++) {
        if (t[j] == i) { // MAJ, i est vu
          dejaVu = true;
        }
      }
      if (!dejaVu) { // pas vu i
        return false;
      }
    }
    // ici on a vu 1,...,n : ok, n case et n numeros, alors aucune doublon
    return true;
  }

  // par ex : {{1,2,3},{6,6,6},{4,7,8}} --> {1,2,3,6,6,6,4,7,8}
  public static int[] aplatir(int[][] t) {
    // assomption :  t est carré
    int len = t.length*t.length;
    int[] res = new int[len];
    // remplir
    int pos = 0; // pour parcourir res
    // pour chaque tab dans t
    for (int i = 0; i < t.length; i++) {
      // parcourir t[i]
      for (int j = 0; j < t.length; j++) {
        res[pos] = t[i][j];
        pos++;
      }
    }
    return res;
  }

  // tester si t est un grille carré
  public static boolean carre(int[][] t) {
    int len1 = t.length; // combien tab sonst dans t ?
    int len2 = t[0].length; // taille du premier tableau
    if (len1 != len2) {
      return false;
    }
    // ici, len1 = len2, on doit tester si chaque t[i] a taille len1
    for (int i = 1; i < t.length; i++) {
      if (len1 != t[i].length) {
        return false;
      }
    }
    // ici tout c'est bon
    return true;
  }

  public static void affiche (int[][] t) {
    for (int i = 0; i < t.length; i++) {
      for (int j = 0; j < t[i].length; j++) {
        System.out.print(t[i][j]+ " ");
      }
      System.out.println();
    }
  }
}