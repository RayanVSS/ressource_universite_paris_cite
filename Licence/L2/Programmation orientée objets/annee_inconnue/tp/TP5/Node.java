import java.util.ArrayList;

public class Node {
    ArrayList<Node> empty = new ArrayList<Node>();
    static String tabs (int indent) {
        if (indent > 1) {
            return "    " + tabs(indent - 1);
        }else{
            return "    ";
        }
    }

    ArrayList<Node> childs(){
        return this.empty;
    }

    String toXML(int indent){
        return null;
    }

    public int size(){
        int acc = 0;
        for(Node n : childs()){
            acc += n.size();
        }
        return 1 + acc;
    }

    public int depth(){
        int p = 1;
        int sm = 0;
        for(Node n : childs())
             sm = n.depth();
            if(sm + 1> p){
                p = sm +1;
        }
        return p ;
    }
}
