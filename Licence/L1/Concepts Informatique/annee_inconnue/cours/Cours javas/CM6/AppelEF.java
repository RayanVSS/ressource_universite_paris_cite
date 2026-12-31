public class AppelEF{
    static int f(int n) {
        int i = 1, r = 1;    // 100, 101 (initialisation des variables locales) 
        while (i <= n) {     // 102 saut cond.
            r = r * i;       // 103
            i = i + 1;       // 104
        }                    // 105 saut incond. 
        return r;            // 106 m.a.j de la valeur de retour de f
    }                        // 107 sortie de f 
    
    static int e(int n, int m){
        int r = 1;           // 200 initialisation de la variable locale
        while (m > 0) {      // 201 saut cond.
            r = r * n;       // 202 
            m = m - 1;       // 203
        }                    // 204 saut incond.
        return r;            // 205 m.a.j. de la val. de retour de e
    }                        // 206 sortie de e
    
    public static void main(String[] args){
        System.out.println("f(5) = " + f(5));    // 1: appel pour f
	// 2: retour 
	System.out.println("e(4,3) = " + e(4,3));  // 3: appel pour e
	// 4: retour
    }   // 5: sortie du main
}
