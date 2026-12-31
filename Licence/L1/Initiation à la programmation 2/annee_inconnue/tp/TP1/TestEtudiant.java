public class TestEtudiant {
	public static void main ( String [] args )
	{
		Etudiant e1 = new Etudiant("Sagir", "Emirhan Faruk", 12345678, 20);
		Etudiant.afficher(e1);
		System.out.println(Etudiant.estAdmis(e1));
		System.out.println(Etudiant.mention(e1));
	}
}