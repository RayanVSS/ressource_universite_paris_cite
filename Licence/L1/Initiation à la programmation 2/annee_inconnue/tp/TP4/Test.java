class Test
{
	public static void main(String[] args)
	{
		Robot premier = new Robot('a', "b");
		Robot seconde = new Robot('b', "r");
		Robot troisiem= new Robot('c', "u");
		Robot quatriem= new Robot('d', "h");
		
		
		Groupe groupe = new Groupe();
		groupe.prendreTete(troisiem);
		groupe.prendreTete(seconde);
		groupe.prendreTete(premier);

		groupe.ajouteNouveau(quatriem);
		
		groupe.affiche();
		
		System.out.println(groupe.bandName());
		premier.chante();
		seconde.chante();
		troisiem.chante();
		quatriem.chante();
		
		groupe.chantez();
		System.out.println("-----------------");
		Groupe groupe2 = groupe.couperAPartirDe('c');
		groupe.affiche();
		groupe2.affiche();
		
		
		
	}
}