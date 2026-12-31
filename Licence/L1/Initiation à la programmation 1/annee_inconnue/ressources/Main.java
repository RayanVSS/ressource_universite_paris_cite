public class Main {

    public static void main(String[] args) {
        System.out.println("Bonjour");
        print(pascal(4));

    }

    public static int[][] pascal(int n) {
        int[][] res = new int[n + 1][n + 1];
        // mettre les 1s
        for (int i = 0; i < res.length; i++) {
            res[i][0] = 1;
            res[i][i] = 1;
        }
        // remplir le reste
        for (int i = 2; i < res.length; i++) {
            for (int j = 1; j < i; j++) {
                res[i][j] = res[i-1][j-1] + res[i-1][j];
            }
        }
        return res;
    }

    public static void print(int[][] tab) {
        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                if (tab[i][j] == 0) {
                    System.out.print("  ");
                } else {
                    System.out.print(tab[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}