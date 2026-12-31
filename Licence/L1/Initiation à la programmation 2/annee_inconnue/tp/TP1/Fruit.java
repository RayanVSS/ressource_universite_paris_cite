public class Fruit {
	public String nom ; // le nom du fruit
	public int poids ; // le poids du fruit en grammes
	Fruit ( String n , int p ){
		this.nom = n;
		this.poids = p; 
		
	}
	public static void afficher(Fruit f)
	{
		System.out.println( "Ce fruit est un(e) " + f.nom + " et pèse " + f.poids + " grammes.");
	}
	static Fruit hybridation(Fruit f1, Fruit f2)
	{
		Fruit new_fruit = new Fruit(f1.nom + f2.nom, f1.poids + f2.poids);
		return new_fruit;
	}
}
