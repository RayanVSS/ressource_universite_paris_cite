import java.util.Random;









public class Main {

    public class A { private class B {
        public int b1; protected int b2; private int b3;
        public B() {
            b1 = 1; b2 = 2; b3 = 3;
        } }
        public class C extends B { private int c4 = 0;
        }
    class D {
        A a = new A();
        public D() {

            }
        }

    }

    public static void main(String[] args) {
        System.out.println(testMethod());



    }

    static int testMethod() {
        try {
            throw new Exception("A");
        } catch (Exception e) {
            return 1;
        } finally {
            return 2;
        }
    }
}