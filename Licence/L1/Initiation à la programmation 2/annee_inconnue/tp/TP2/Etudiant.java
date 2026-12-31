public class Etudiant {
	final String prenom ; // le prenom ,
	final String nom ; // le nom et
	double note ; // la note de l ’ etudiant ( sur 20).
	static int nombreDEtudiants = 0; // le nombre d ’ etudiants dans la promo
	static double sommeDesNotes = 0; // la somme des notes des etudiants
	Etudiant(String prenom, String nom, double note)
	{
		this.prenom = prenom;
		this.nom = nom;
		this.note = note;
		nombreDEtudiants++;
		sommeDesNotes += note;
	}
	void afficher()
	{
		System.out.println(this.nom + this.prenom + " : " + this.note);
	}
	boolean estAdmis()
	{
		return this.note >= 10;
	}
	boolean meilleurQueLaMoyenne()
	{
		return this.note >= moyenne();
	}
	void modifierNote(double nouvelleNote)
	{
		double diff = nouvelleNote - this.note;
		this.note = nouvelleNote;
		sommeDesNotes += diff;
	}
	
	
	
	static void afficher(Etudiant e)
	{
		System.out.println(e.nom + e.prenom + " : " + e.note);
	}
	static double moyenne()
	{
		return sommeDesNotes / nombreDEtudiants;
	}
}
