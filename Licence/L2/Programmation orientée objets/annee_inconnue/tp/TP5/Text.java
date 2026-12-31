public class Text extends Node{
    String t;

    public Text(String s){
        this.t = s;
    }

    @Override
    String toXML(int indent){
        return tabs(indent) + this.t + "\n";
    }
}
