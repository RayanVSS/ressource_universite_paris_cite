package poly;


import java.util.ArrayList;
import java.util.List;

// on choisit enum car on veut un singleton
enum X implements Polynom {
    X;

    @Override
    public int value(int x) {
        return x;
    }

    @Override
    public List<Integer> develop() {
        return List.of(0, 1);
    }

    @Override
    public Polynom diff() {
        return Polynom.constant(1);
    }
}

record Const(int a) implements Polynom {
    @Override
    public int value(int x) {
        return a;
    }

    @Override
    public String toString() {
        return String.format("(%d)", a);
    }

    @Override
    public List<Integer> develop() {
        return List.of(a);
    }

    @Override
    public Polynom diff() {
        return Polynom.constant(0);
    }
}

record Sum(Polynom p, Polynom q) implements Polynom {
    @Override
    public int value(int x) {
        return p.value(x) + q.value(x);
    }

    @Override
    public String toString() {
        return  String.format("(%s + %s)", p, q);
    }

    @Override
    public List<Integer> develop() {
        var l1 = p.develop();
        var l2 = q.develop();
        List<Integer> longList, shortList;
        if (l1.size()>= l2.size()) {
            longList = l1;
            shortList = l2;
        } else {
            shortList=l1;
            longList=l2;
        }
        var res = new ArrayList<>(longList);
        for (int i = 0; i < shortList.size(); i++) res.set(i, shortList.get(i) + longList.get(i));

        return res;
    }

    @Override
    public Polynom diff() {
        return Polynom.plus(p.diff(), q.diff());
    }
}

record Product(Polynom p, Polynom q) implements Polynom {
    @Override
    public int value(int x) {
        return p.value(x) * q.value(x);
    }


    @Override
    public String toString() {
        return  String.format("%s%s", p, q);
    }

    @Override
    public List<Integer> develop() {
        var l1 = p.develop();
        var l2 = q.develop();
        List<Integer> longList, shortList;
        if (l1.size()>= l2.size()) {
            longList = l1;
            shortList = l2;
        } else {
            shortList=l1;
            longList=l2;
        }
        var res = new ArrayList<Integer>(shortList.size()+longList.size()+1);
        for (int degree = 0; degree <= shortList.size()+longList.size() - 2; degree++) {
            var sum = 0;
            var from = Integer.max(0,degree - longList.size() + 1);
            var to = Integer.min(degree+1,shortList.size());
            for (int j = from; j < to; j++) sum+= shortList.get(j)
                    * longList.get(degree-j);
            res.add(sum);
        }

        return res;
    }


    @Override
    public Polynom diff() {
        return Polynom.plus(Polynom.times(p.diff(), q), Polynom.times(p, q.diff()));
    }
}
