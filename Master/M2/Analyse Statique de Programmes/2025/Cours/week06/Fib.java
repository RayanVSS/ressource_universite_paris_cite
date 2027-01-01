class Fib {

    public static int fib(int z, int u) {
        if (z < 3){
            return u+1;
        }
        int v = fib(z-1, u);
        return fib(z-2, v);
    }
    
    public static void main(String[] args) {
        assert(fib(6, 0) == 8);
        System.out.println("OK.");
    }
}
