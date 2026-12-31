import java.util.ArrayList;

public class Element extends Node{
    String s;
    ArrayList<Node> a;

    public Element(String tag){
        this.s = tag;
        this.a = new ArrayList<Node>();
    }
    public Element(String tag,Node... childs){
        this(tag);
        add(childs);
    }

    public ArrayList<Node> childs(){
        return a;
    }

    public void add(Node... child){
        for(Node i : child){
            a.add(i);
        }
    }

    public String toXML(int indent){
        String renvoie =tabs(indent) + "<" + s + "> \n";
        for(Node n : a) {
            renvoie = renvoie + n.toXML(indent + 1);
        }
        return renvoie + tabs(indent) + "</" + s + "> \n";
    }


}
