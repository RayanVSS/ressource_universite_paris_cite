public class JAVATP6{
	
    //Exercice 1

    public static void verif (String[] tab){
		for (int i =0; i<tab.length;i++){
			System.out.print(tab[i]+" ");
		}
		System.out.println("\n");
		}

	public static void verifchar (char[] tab){
		for (int i =0; i<tab.length;i++){
			System.out.print(tab[i]+" ");
		}
		System.out.println("\n");
		}

	public static void verifInt (int[] tab){
		for (int i =0; i<tab.length;i++){
			System.out.print(tab[i]+" ");
		}
		System.out.println("\n");
		}

    
    public static String[] Ajout (String mot, String[] renvoie){
	String[] tab = new String[renvoie.length+1];
	for(int i=0; i<renvoie.length;i++){
	    tab[i] = renvoie[i];
	}
	tab[tab.length-1]= mot;
	// verif(tab);
	return tab;
    }


    
    public static boolean appartient(String[] list, String mot){
	boolean present = false;
	for(int i=0; i<list.length;i++) {
	    if(mot.equals(list[i])){
		present = true;
	    }
	}
	// verif (list);
	// System.out.println(mot);
	// System.out.println(present);
	    
	return present;
    }

	public static boolean appartientChar(char[] list, String mot){
		boolean present = false;
		for(int i=0; i<list.length;i++) {
		    if(mot == list[i]){
			present = true;
			}
		}
		return present;
		}
 
	public static char[] AjoutcharBis(char[] u, char mot){
		//verifchar(u);
		//System.out.println(mot);
		char[] renvoie = new char[u.length+1];
		for(int i =0; i< u.length;i++){
			//verifchar(renvoie);
			//verifchar(u);
			renvoie[i] = u[i];
			//verifchar(renvoie);
		}
		//verifchar(renvoie);
		renvoie[renvoie.length-1] = mot;
		return renvoie;
	}

	public static char[] AjoutChar (char [] u, String[] tabf){
	char ajout = ' ';
	String temp = tabf[0];
	char[] renvoie = new char[1]; 
	renvoie [0] = temp.charAt(0);
	//verifchar(renvoie);
	for(int i = 1; i<tabf.length;i++){
		//verifchar(renvoie);
		if(tabf[i].length() == 1){ 
			renvoie = AjoutcharBis(renvoie,tabf[i].charAt(0));
		}
		else{
			ajout = tabf[i].charAt(tabf[i].length()-1);
			renvoie = AjoutcharBis(renvoie,ajout);


		}
		}
	
	return renvoie;
	}


	public static int[] AjoutIntBis (int[] t){
		//verifInt(t);
		//System.out.println(chiffre);
		int[] renvoie = new int[t.length+1];
		for(int i =0; i< t.length;i++){
			//verifchar(renvoie);
			//verifchar(u);
			renvoie[i] = t[i];
			//verifint(renvoie);
		}
		//verifchar(renvoie);
		renvoie[renvoie.length-1] = -1;
		return renvoie;
	}
	public static int[] position (int[]renvoie, String mot, String[] tabf){
		String cherche = "";
		boolean present = false;
		for(int o = 0; o<mot.length()-1;o++){
			cherche = cherche + mot.charAt(o);
		}
		int position = 0;
		String temp = tabf[position];
		int[] tab = new int[renvoie.length+1];
		//System.out.println(cherche);
	
		
		while (present != true){
		//	System.out.println( position);
		//	System.out.print(temp+ " ");
			if(cherche.equals(temp)){
				present = true;
				tab[renvoie.length] = position;
			}
			position +=1;
			temp = tabf[position];
		}
		
		for(int i=0; i<renvoie.length;i++){
			tab[i] = renvoie[i];
		}
		System.out.print("\n");
		//verifInt(tab);
		return tab;

	}


	public static int[] AjoutInt (int[] t, String[] tabf){
		int[] renvoie = new int[0];
		String mot = "";

		for(int i=0;i<tabf.length;i++){
			if (tabf[i].length()==1){
				renvoie = AjoutIntBis(renvoie);
			}
			else{
				mot = tabf[i];
				renvoie = position (renvoie, mot, tabf);

			}
		}
		return renvoie;

	}


    public static int LZencode(String mot, char[] u, int[] t ){
	String ajouter = "";
	String[] tab = new String[0];
	

	
	//Lempel-Ziv
	for(int i =0; i< mot.length();i++){
	    ajouter = ajouter + mot.charAt(i);

	    // System.out.println(ajouter);

	    if(appartient(tab, ajouter) == false){
		tab = Ajout(ajouter, tab);
		ajouter = "";
	    }
	}

       	String[] tabf = new String[tab.length+1];
	for(int i=0; i<tab.length;i++){
	    tabf[i] = tab[i];
	}
	tabf[tabf.length-1]= ajouter;

	

	//Table u
	u = new char[0];
	u = AjoutChar(u,tabf);


	//Table t
	t = new int[0];
	t = AjoutInt(t,tabf);
	
	verif(tabf);
	verifInt(t);
	verifchar(u);
	return tabf.length ;
    }



    //Exercice 2
	public static String Concatenation (int[] t, char [] u, int position){
		//System.out.println(position);
		int regard = position;
		String temp = "";
		String[] stock = new String[position-1];
		int where = 0;
		while (regard != -1){
			stock[where] = String.valueOf(u[regard]);
			regard = t[regard];
			where += 1;
		}
		//verif(stock);
		for(int i =stock.length-1; -1<i; i--){
			if (stock[i] != null){
				temp = temp + stock[i];
			}

		}
		//System.out.println(temp);
		return temp;

	}

	public static String LZdecode (int[] t,char[] u){
		String renvoie = "";
		String temp = "";
		for(int i =0; i<t.length; i++){
			if (t[i]== -1){
				renvoie = renvoie + String.valueOf(u[i]);
			}
			else {
				temp = Concatenation (t,u,i);
				renvoie = renvoie + temp;


			}
		}
		return renvoie;
	}
    


    



    public static void main (String[] args){
	char[] u = {' '};
	int[] t = {0};
	 System.out.println(LZencode("loulalacunelacustre", u, t ));
	    
	int [] bougnou = {-1, -1, -1, 0, 3, 2, -1, 4, -1, -1, -1, -1};
	char [] boubou = {'l', 'o', 'u', 'a', 'c', 'n', 'e', 'u', 's', 't', 'r', 'e'};

	System.out.println(LZdecode(bougnou, boubou));



	
	}

}
