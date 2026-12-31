public class Box <T>{
    private T v;
    public Box(T v){
        this.v = v;
    }

    public static <S> Box<S> build(S r){
        return new Box<>(r);
    }
}
