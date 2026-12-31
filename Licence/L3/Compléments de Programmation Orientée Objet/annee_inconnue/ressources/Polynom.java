package poly;

import java.util.List;

public sealed interface Polynom
        permits X, Const, Product, Sum {


    static Polynom constant(int a) {
        return new Const(a);
        //return null; /* à implémenter */
    }

    static Polynom X = poly.X.X; /* à compléter */

    static Polynom plus(Polynom p, Polynom q) {
        return new Sum(p,q);
        //return null; /* à implémenter */
    }

    static Polynom times(Polynom p, Polynom q) {
        return new Product(p, q);
        //return null; /* à implémenter */
    }

    int value(int x);

    List<Integer> develop();

    Polynom diff();
}
