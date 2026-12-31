public class Tableau1 {

    // Variables : t dans R0
    public static void main(String[] args) {
        int[] t = new int[3];  // 0: malloc R0, 3 
        t[0] = 5;              // 1: move [R0], 5
        t[1] = t[0] + 3;       // 2: add [R0+1], [R0], 3
        t[2]++;                // 3: add [R0+2], [R0+2], 1
    }                          // 4: halt

}
