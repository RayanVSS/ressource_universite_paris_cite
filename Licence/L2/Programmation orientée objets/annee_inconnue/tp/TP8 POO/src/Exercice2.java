public class Exercice2 {
    class A extends Exception {}
    class B extends Exception {}
    class C extends B{}
    public void a ( ) throws A {throw new A( ) ; }
    public void b ( ) throws B {throw new B ( ) ; }
    public void c ( ) throws B, C {throw new C ( ) ; }
    public void d ( ) throws A, B, C {}

    public void func()
    {
        //1
        try { a ( ) ; b ( ) ; }
        catch (A e ) { System.out.println ( "A" ) ; }
        catch (B e ) { System.out.println ( "B" ) ; }
        // aiche A

        //2
        try { a ( ) ; b ( ) ; }
        catch (B e ) { System.out.println ( "B" ) ; }
        catch (A e ) { System.out.println ( "A" ) ; }

        //3
        try { b ( ) ; a ( ) ; }
        catch (A e ) { System.out.println ( "A" ) ; }
        catch (B e ) { System.out.println ( "B" ) ; }

        //4
        try { c ( ) ; }
        catch (B e ) { System.out.println ( "B" ) ; }
        //catch (C e ) { System.out.println ( "C" ) ; } // Excepion C has aleady een cauh

        //5
        try { c ( ) ; }
        catch (C e ) { System.out.println ( "C" ) ; }
        catch (B e ) { System.out.println ( "B" ) ; }

        //6
        try { d ( ) ; }
        catch (A e ) { System.out.println ( "A" ) ; }
        catch (B e ) { System.out.println ( "B" ) ; }
        finally { System.out.println ("Finally") ; }

        //7
        //try { a ( ) ; }
        //catch (A e ) { System.out.println ( "A" ) ; b ( ) ; } // Unhandled excepion: B
        //finally { System.out.println ("Finally") ; }

        //8
        //try { a ( ) ; } // Unhandled exception: A
        //finally { System.out.println ("Finally") ; b ( ) ; } // Unhandled exception: B

        /*
        A
        A
        B
        B
        C
        Finally
        AFinally et leve l'exeption B
        Finally et leve l'exeption B
        */
    }

    public static void main(String[] args)
    {
        Exercice2 bruh = new Exercice2();
        bruh.func();
    }
}