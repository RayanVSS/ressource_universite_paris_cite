class Partiel2018 {
	static int i =0 , j , km =20 , mun =20;
	
	static void tirs (){
		System . out . println ( " debut tirs " ); // ic = 100
		for ( j =1; j <=5; j ++){  // ic = 101 mise a jour de val de j
			// ic = 102 saut conditionnel a 105
			cible ();  // ic = 103 appel cible
			 // ic = 104 point de retour de cible
		} // ic = 105 saut inconditionnelle a 101
		System . out . println ( " fin tirs " ); // ic = 106
	} // ic = 107
	static void cible (){
		System . out . println ( " cible " + j ); // ic = 200
		mun --; // ic = 201
	} // ic = 202
	static void tour (){
		System . out . println ( " dans le tour " +(++ i )); // ic = 300
		km -=4; // ic = 301
	} // ic = 302
	public static void main ( String [] args ){
		tour (); // ic = 1
		 // ic = 2 point de retour de tour
		while (i <=4){ // ic = 2 saute cond vers 8
			tirs (); // ic = 3 appel tirs
			 // ic = 4 point de retour de tirs
			tour (); // ic = 5 appel tour
			 // ic = 6 point de retour de tour
		} // ic = 7 saut inconditionnelle vers 2
	} // ic = 8
}
