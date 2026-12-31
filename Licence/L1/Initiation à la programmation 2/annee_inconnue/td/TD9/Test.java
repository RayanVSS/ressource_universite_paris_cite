public class Test
{
	public static void main(String[] args)
	{
		// Creating persons
		Personne personne1 = new Personne("Alice", "Smith");
		Personne personne2 = new Personne("Bob", "Jones");
		Personne personne3 = new Personne("Charlie", "Johnson", personne1, personne2);
		Personne personne4 = new Personne("Dave", "Wilson", personne1, personne2);
		Personne personne5 = new Personne("Eve", "Brown", personne4, personne3);

		// Testing estFrereOuSoeur method
		assert(personne3.estFrereOuSoeur(personne4)); // true
		assert(personne1.estFrereOuSoeur(personne2)); // false
		assert(personne3.estFrereOuSoeur(personne5)); // false

		// Testing estCousinGermain method
		assert(personne3.estCousinGermain(personne5)); // true
		assert(personne1.estCousinGermain(personne2)); // false
		assert(personne3.estCousinGermain(personne4)); // false

		// Testing nbAscendants method
		assert(personne5.nbAscendants() == 6);

		// Testing possedeCommeAscendant method
		assert(personne5.possedeCommeAscendant(personne3)); // true
		assert(personne5.possedeCommeAscendant(personne4)); // true
		assert(personne5.possedeCommeAscendant(personne1)); // true
		assert(!personne5.possedeCommeAscendant(personne2)); // false
		assert(!personne4.possedeCommeAscendant(personne5)); // false

		// Testing distanceDAscendance method
		assert(personne5.distanceDAscendance(personne3) == 0);
		assert(personne5.distanceDAscendance(personne1) == 1);
		assert(personne5.distanceDAscendance(personne2) == 1);
		assert(personne5.distanceDAscendance(personne4) == 1);
		assert(personne3.distanceDAscendance(personne5) == -1);

		// Testing afficheAscendantUn method
		personne5.afficheAscendantUn(personne1); // Alice Smith
		personne5.afficheAscendantUn(personne2); // Bob Jones
		personne5.afficheAscendantUn(personne3); // Charlie Johnson, enfant de Alice Smith et Bob Jones
		personne5.afficheAscendantUn(personne4); // Dave Wilson, enfant de Alice Smith et Bob Jones
		personne5.afficheAscendantUn(new Personne("Frank", "Davis"));

		// Testing nbDeGenerations method
		assert(personne5.nbDeGenerations() == 3);
		assert(personne1.nbDeGenerations() == 1);
		assert(personne3.nbDeGenerations() == 2);

		// Testing Verification method
		Personne personne6 = new Personne("George", "Jones", personne1, personne3);
		assert(!personne1.Verification());
		assert(!personne2.Verification());
		assert(personne3.Verification());
		assert(personne4.Verification());
		assert(personne5.Verification());
		assert(!personne6.Verification());

	}
}