public class Test {
	
	public static void main ( String [] args )
	{
		Fruit f = new Fruit ( " pamplemousse " , 330);
		Fruit pomme = new Fruit ( " pomme " , 300);
		Fruit fraise = new Fruit ( " fraise " , 40);
		Fruit h = f ;
		Fruit.afficher(f);
		Fruit.afficher(pomme);
		Fruit.afficher(h);
		Fruit fp = Fruit.hybridation(f, pomme);
		Fruit.afficher(fp);
		Fruit[] ft = new Fruit[3];
		ft[0] = f;
		ft[1] = pomme;
		ft[2] = fp;
		Panier pn = new Panier(ft);
		Panier.afficher(pn);
		Panier nnp = Panier.hybridePanier(fraise, pn);
		Panier.afficher(nnp);
		System . out . println ( " Test Termine " );
	}
}
