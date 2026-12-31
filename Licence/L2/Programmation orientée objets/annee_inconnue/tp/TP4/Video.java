public class Video extends Media{

    public Video(String t) {
        super(t);
    }
    @Override
    public String toString() {
        return "C'est une Video - " + super.toString();
    }
}
