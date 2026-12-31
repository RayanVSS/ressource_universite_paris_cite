public class Etudiant {
	String nom , prenom ; // les nom et prenom de l’etudiant
	int num ; // le numero d’etudiant
	int note ; // la note de l’etudiant ( sur 20)
	Etudiant(String nom, String prenom, int num, int note)
	{
		this.nom = nom;
		this.prenom = prenom;
		this.num = num;
		this.note = note;
	}
	public static void afficher(Etudiant etu)
	{
		System.out.println(etu.nom + " " + etu.prenom + " (" + etu.num + "): " + etu.note);
	}
	public static boolean estAdmis(Etudiant etu)
	{
		return etu.note >= 10;
	}
	public static String mention(Etudiant etu)
	{
		if (etu.note >= 16 && etu.note <= 20)
		{
			return "Très bien";
		}
		else if (etu.note >= 14)
		{
			return "Bien";
		}
		else if (etu.note >= 12)
		{
			return "Assez bien";
		}
		else if (etu.note >= 10)
		{
			return "Passable";
		}
		else if (etu.note >= 0)
		{
			return "Ajourné";
		}
		else 
		{
			return "Note invalide";
		}
	}
}