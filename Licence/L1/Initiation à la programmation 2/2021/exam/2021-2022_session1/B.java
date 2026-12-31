public class B {
    private int x;
    private B next;

    public B(int a, B n) {
        x = a;
        next = n;
    }

    public int getX() {
        return x;
    }

    public void setX(int a) {
        x = a;
    }

    public B getNext() {
        return next;
    }

    public void setNext(B n) {
        next = n;
    }

    public void affichePastMilieu() {
        B tortue = this;
        B lievre = this;
        while (lievre != null) {
            if (lievre.getNext() != null) {
                tortue = tortue.getNext();
                lievre = lievre.getNext().getNext();
            } else {
                lievre = null;
            }
        }
        System.out.println(tortue.getX());
    }
	
	public static boolean isListe(B tortue, B lievre) {
		if (lievre == null || lievre.getNext() == null) {
			return true; // the hare has not passed the tortoise again
		} else if (tortue == lievre || tortue.getNext() == lievre) {
			return false; // the list contains a loop
		} else {
			return isListe(tortue.getNext(), lievre.getNext().getNext());
		}
	}

}