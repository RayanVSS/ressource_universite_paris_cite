public class Document {
    Node n;

    public Document(Node root){
        this.n = root;
    }

    @Override
    public String toString(){
        if (n == null){
            return "";
        }else{
            return n.toXML(0);
        }
    }

    public int size(){
        if(n == null){
            return 0;
        }else{
            return n.size();
        }
    }

    public int depth(){
        if(n == null){
            return 0;
        }else{
            return 1 + n.depth();
        }
    }
}
