public class OrderPair <T,S> implements Pair<T,S>{
    private T fst;
    private S snd;

    public OrderPair(T fst, S snd){
        this.fst = fst;
        this.snd = snd;
    }
    @Override
    public T getFst() {
        return this.fst;
    }

    @Override
    public S getSnd() {
        return this.snd;
    }

    public Pair<T, S> reverse() {
        return (Pair<T, S>) new OrderPair<S,T>(snd,fst);
    }
}
