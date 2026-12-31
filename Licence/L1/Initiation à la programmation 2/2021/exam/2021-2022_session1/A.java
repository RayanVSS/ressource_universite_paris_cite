public class A {
    private B tete;

    public A(B t) {
        tete = t;
    }

    public B getTete() {
        return tete;
    }

    public void setTete(B t) {
        tete = t;
    }

    public void affichePastMilieu() {
        if (tete != null) {
            tete.affichePastMilieu();
        }
    }
	
	public boolean isListe()
	{
		if(tete == null)
		{
			return true;
		}
		return B.isListe(tete, tete);
	}

}