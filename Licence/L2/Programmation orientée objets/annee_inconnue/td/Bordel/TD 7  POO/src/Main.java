public class Main {

    interface Predicate{
        boolean test(int n);

    }
    public static void main(String[] args) {
        //Exercice 1
        //a)
        A a = new A();
        A.B b = a.new B() ;
        A.C c  = new A.C();
        b.miB();
        c.miC();
        A.C.msC();

        /*b)
        A.sA;
        A.B.sB;
        A.C.sC;
       */


    }
}