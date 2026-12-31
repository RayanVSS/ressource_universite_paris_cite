public class MyClass {
    public static String description(Animal a){
    String sexe;
    if (a.sexe == 'm') {sexe = "mâle";}
    else {sexe = "femelle";}
    return ("Je m’appelle " + a.nom + ", je suis un " + a.espece + " " + sexe + ", j’ai " + a.age + " jours et je pèse " + a.poids + " kg. ");

    }
    public static String descriptionBis(Animal a){
    String sexe;
    if (a.sexe == 'm') {sexe = "mâle";}
    else {sexe = "femelle";}
    return ("Je m’appelle " + a.nom + ", je suis un " + a.espece + " " + sexe + ", j’ai " + (a.age/365) + " ans et " + (a.age%365) + " jours, et je pèse " + a.poids + " kg. ");

    }
    public static void nourrir(Animal a)
    {
        a.faim -= 1;
        if(a.faim < 0)
        {
            a.faim = 0;
            a.poids = (a.poids / 100) * 110;
        }
    }
    public static Animal lePlusGros(Animal[] at)
    {
        Animal pgp = at[0];
        for (Animal an:at)
        {
            if(an.poids > pgp.poids)
            {
                pgp = an;
            }
        }
        return pgp;
    }
	
	public static Animal reproduction(Animal a1, Animal a2)
	{
		
		char sexe = 'm';
		int hazard = (int) Math.round(Math.random() * 10);
		if(hazard < 5)
		{
			sexe = 'f';
		}
		
		int poids = (int) Math.round(Math.random()*(a2.poids - a1.poids) + a1.poids);
		if(a1.poids > a2.poids)
		{
			poids = (int) Math.round(Math.random()*(a1.poids - a2.poids) + a2.poids);
		}
		String nom = "(" + a1.nom + a2.nom + ")";
		Animal temp = Animal(nom, sexe, 0, poids, a1.espece, 0);
		
		if(a1.sexe != a2.sexe && a1.espece == a2.espece && a1.faim < 5 && a2.faim < 5)
		{
			return temp;
		}
		temp.poids = 0;
		return temp;
	}
	
    public static void main(String args[]) {
		int x=10;
		int y=25;
		int z=x+y;
		Animal Marti = new Animal("Marti", 'm', 5365, 300, "zèbre", 0);
		Animal Gloria = new Animal("Gloria", 'f', 7365, 1000, "hippopotame", 2);
		Animal Rico = new Animal("Rico", 'm', 1129, 30, "manchot", 0);
		
		Gloria.poids = Gloria.poids - 50;

		System.out.println(descriptionBis(Gloria));
		nourrir(Gloria);
		nourrir(Gloria);
		nourrir(Gloria);
		System.out.println(descriptionBis(Gloria));

		Animal[] at = new Animal[3];
		at[0] = Marti;
		at[1] = Gloria;
		at[2] = Rico;
		System.out.println(lePlusGros(at).nom);
		
		
    }
}