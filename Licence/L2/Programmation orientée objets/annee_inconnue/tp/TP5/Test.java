public class Test {

    public static void main(String[] args) {

	  System.out.println("-----\nTEST 1\n------");
	  Document document = 
	  new Document(
	  new Element("html",
	  new Element("body",
	  new Text("some text"),
	  new Element("em",
	  new Text("emphasized text")
	  ),
	  new Element("p",
	  new Text("paragraph"),
	  new Element("b", 
	  new Text("bold text")
	  ),
	  new Text("more text")
	  )	
	  )
	  )
	  );
	  System.out.println(document);
	  System.out.println("SIZE  : " + document.size());
	  System.out.println("DEPTH : " + document.depth());

      //System.out.println("-----\nTEST 2\n------");
	 // System.out.println(Parser.parse("list.txt"));

    }
}
