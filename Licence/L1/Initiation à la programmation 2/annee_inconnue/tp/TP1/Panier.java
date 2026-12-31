public class Panier {
	Fruit[] ft;
	Panier(Fruit[] f)
	{
		this.ft = f;
	}
	public static void afficher(Panier p)
	{
		System.out.println("Voici les contenus de panier:");
		for(Fruit f : p.ft)
		{
			Fruit.afficher(f);
		}
	}
	public static Panier hybridePanier(Fruit f, Panier p)
	{
		Panier np;
		Fruit[] nft = new Fruit[p.ft.length];
		for(int i = 0; i < p.ft.length; i++)
		{
			nft[i] = Fruit.hybridation(f, p.ft[i]);
		}
		np = new Panier(nft);
		return np;
	}
}
