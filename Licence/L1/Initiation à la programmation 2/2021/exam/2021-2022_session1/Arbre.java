public class Arbre
{
	private Noeud sommet;
	
	public boolean arbreAnid()
	{
		if(sommet == null)
		{
			return false;
		}
		int hauteur = sommet.nbEtage();
		sommet.setAllDistances(0);
		int[] nbNidsADistance = new int[hauteur];
		sommet.recensement(nbNidsADistance);
		for(int i : nbNidsADistance){ if(i != 1) {return false;}} return true;
	}
	
	public Noeud getSommet() {
        return sommet;
    }

    public void setSommet(Noeud sommet) {
        this.sommet = sommet;
    }
}