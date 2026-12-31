interface Affichable {
    public void afficher();
}

interface Deplacable {
    public void deplacer(int dx,int dy);
}

class Point implements Deplacable {
    private int x;
    private int y;
    public Point(int x, int y) { this.x = x; this.y = y; }
    public Point(Point p) { this(p.x,p.y); }
    public void deplacer(int dx,int dy) { x += dx; y += dy; }
    public String toString() { return "("+x+","+y+")"; }
}

class Segment implements Deplacable, Affichable {
    private Point p1, p2;
    public Segment(Point p1, Point p2) {
	this.p1  = new Point(p1);
	this.p2 = new Point(p2);
    }
    public Segment(int x1,int y1,int x2, int y2) {
	p1 = new Point(x1,y1);
	p2 = new Point(x2,y2);
    }
    public void afficher() {
	System.out.println("Segment: "+p1+"-->"+p2);
    }
    public void deplacer(int dx, int dy) {
	p1.deplacer(dx,dy);
	p2.deplacer(dx,dy);
    }
}

class Triangle implements Deplacable, Affichable {
    private Point p[];
    public Triangle(Point p1, Point p2, Point p3) {
	p = new Point[3];
	p[0] = new Point(p1);
	p[1] = new Point(p2);
	p[2] = new Point(p3);
    }
    public Triangle(Triangle t) {
	this(t.p[0],t.p[1],t.p[2]);
    }
    public Triangle(int x1,int y1,int x2,int y2,int x3,int y3) {
	p = new Point[3];
	p[0] = new Point(x1,y1);
	p[1] = new Point(x2,y2);
	p[2] = new Point(x3,y3);
    }
    public void afficher() {
	System.out.println("Triangle: "+p[0]+"-->"+p[1]+"-->"+p[2]);
    }
    public void deplacer(int dx,int dy) {
	for (int i=0; i<3; i++) p[i].deplacer(dx,dy);
    }
}

public class Graphique {
    public static void afficher(Affichable []a) {
	System.out.println("Voici les figures:");
	for (int i=0; i<a.length; i++) if (a[i]!=null) a[i].afficher();
	System.out.println("-----");
    }
    public static void main(String []args) {
	Affichable []lesFigures;

	lesFigures = new Affichable[5];
	lesFigures[0] = new Segment(0,0,5,5);
	lesFigures[1] = new Triangle(0,0,2,2,1,2);
	lesFigures[2] = new Segment(12,0,5,55);
	lesFigures[3] = new Triangle(0,0,2,22,31,32);
	lesFigures[4] = new Segment(20,0,25,5);
	afficher(lesFigures);
    }
}