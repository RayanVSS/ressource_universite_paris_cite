public class BlocR extends Bloc {
	private int valeurDeRetour ;
	public BlocR ( int adresseDeRetour ) { //appelant
		super ( adresseDeRetour );
	}
	public int getVal () { //appelant
		return this . valeurDeRetour ;
	}
	public void setVal ( int valeurDeRetour ) { //appelé
		this . valeurDeRetour = valeurDeRetour ;
	}
}