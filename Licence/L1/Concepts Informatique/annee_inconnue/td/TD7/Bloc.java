public class Bloc {
	private int adresseRetour;
	public Bloc ( int adr ) { //appelant
		this . adresseRetour = adr;
	}
	public int getAdresse () { //appelé
		return this . adresseRetour;
	}
}