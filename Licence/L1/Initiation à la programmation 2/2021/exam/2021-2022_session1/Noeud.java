public class Noeud
{
	private boolean nidIci;
	private int distanceSommet;
	private Noeud filsG;
	private Noeud filsD;
	
	public Noeud(boolean nid, int ds, Noeud fg, Noeud fd)
	{
		nidIci = nid;
		distanceSommet = ds;
		filsG = fg;
		filsD = filsD;
	}
	
	public int nbEtage()
	{
		int g = 0;
		int d = 0;
		if(filsG != null)
		{
			g = 1 + filsG.nbEtage();
		}
		if(filsD != null)
		{
			d = 1 + filsD.nbEtage();
		}
		return 1 + Math.max(g, d);
	}
	
	public void setAllDistances(int n)
	{
		distanceSommet = n;
		if(filsG != null)
		{
			filsG.setAllDistances(n + 1);
		}
		if(filsD != null)
		{
			filsD.setAllDistances(n + 1);
		}
	}
	
	public void recensement(int[] t)
	{
		if(distanceSommet < t.length)
		{
			if(nidIci)
			{
				t[distanceSommet] += 1;
			}
			if(filsG != null)
			{
				filsG.recensement(t);
			}
			if(filsD != null)
			{
				filsD.recensement(t);
			}
		}
	}
	
	// getters
    public boolean isNidIci() {
        return nidIci;
    }

    public int getDistanceSommet() {
        return distanceSommet;
    }

    public Noeud getFilsG() {
        return filsG;
    }

    public Noeud getFilsD() {
        return filsD;
    }

    // setters
    public void setNidIci(boolean nidIci) {
        this.nidIci = nidIci;
    }

    public void setDistanceSommet(int distanceSommet) {
        this.distanceSommet = distanceSommet;
    }

    public void setFilsG(Noeud filsG) {
        this.filsG = filsG;
    }

    public void setFilsD(Noeud filsD) {
        this.filsD = filsD;
    }
}