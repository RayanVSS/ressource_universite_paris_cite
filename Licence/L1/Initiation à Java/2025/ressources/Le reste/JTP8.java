import java.util.Random;
public class JTP8{


    //Exercice 1

    public static void printArray (int[] l){
	for(int i = 0; i< l.length ;i++){
	    System.out.print(l[i]+" ");
	}
    }

    public static void printArrayOfArrays(int[][] l){
	for(int i = 0; i< l.length ;i++){
	    printArray(l[i]);
	    System.out.print("\n");
	}
	
    }

    //Exercice 2

    public static int somme (int [] nbr){
	int resultat = 0;
	for(int i = 0; i< nbr.length;i++){
	    resultat = resultat + nbr[i];
	}
	return resultat;
    }
    
    public static void  rowSums (int[][] l){
	int[] tab = new int[l.length];
	for(int i = 0; i< l.length; i++){
	    tab[i] = somme(l[i]);  
	}
	printArray(tab);
	System.out.print("\n");

    }


    //Exercice 4

    static  Random  rand = new  Random ();
    
    public  static  int  randRange (int a, int b) {
	return (rand.nextInt(b-a) + a);

    }
    
    
    public static int[][] createGraph (int n){
	int[][] tabf = new int[n][n];
	int[] tab1 = new int[n];
	int[] tab2 = new int[n];
	for(int i = 0; i<tab1.length;i++){
	    tab1[i] = randRange(0, 2);
		tab2[i] = randRange(0,2);
	}

	for(int o = 0; o<tab1.length; o++){
	    tabf[0][o] = tab1[o];
		tabf[1][o] = tab2[o];
	}
	
	for(int k = 0; k<tab1.length;k++){
	    if( tab1[k] == 1){
		tabf[k][0] = 1;
	    }
		if(tab2[k] == 1){
		tabf[k][1] = 1;
		}
	}
	tabf[0][0] = 0 ;
	tabf[1][1] = 0;
	return(tabf);
    }
    

       
    public static int friends_nbr (int [] [] R, int a){
	int[] tab = R[a];
     	int renvoie = somme(tab);
      	return renvoie;
    }

    

    public static int [] friends (int[][] R, int a){
		int[] tab1 = R[a] ;
		int temp = 0;

		if (friends_nbr (R, a-1)==0){
		int[] tabv = new int[0];
			return tabv;
		}

		else{
		int[] tabf = new int[friends_nbr(R,a)];

	    for(int i = 0; i<tab1.length -1;i++){
			if(tab1[i]==1){
				tabf[temp] = i+1;
				temp += 1;
				}
			}
			return tabf;
		}
	}
	

	public static int[] popular (int[][] R){
		int[][] tabR = R;
		int[] classement = new int [R.length];

		for(int o = 0; o < R.length ; o++){
			classement[o] = o;
		}


		for(int i = 1; i<classement.length;i++){
			int temp = i;
			while((friends_nbr (tabR , i-1)) < (friends_nbr(tabR, i)) &&  temp > 0 ) {
				int connecteur = classement [temp-1];
				classement[temp - 1] = classement[temp];
				classement[temp] = connecteur ;

				int[] connecteurR = tabR [temp-1];
				tabR[temp - 1] = tabR[temp];
				tabR[temp] = connecteurR;

				temp -=1;

			}
		}
		return classement;
	}




	public static int[] common_friends (int[][] R,int a, int b){
		int[] tab1 = R[a];
		int[] tab2 = R[b];
		int temp = 0;

		for(int i =0; i<tab1.length;i++){
			if( tab1[i]== 1 && tab2[i]==1){
				temp +=1;
			}
		}

		int[] tabf = new int[temp];
		int position = 0;
		for(int o =0; o<tab1.length;o++){
			if( tab1[o]== 1 && tab2[o]==1){
				tabf[position] = o;
				position += 1;
			}
		}
		return tabf;
	}


	// Je n'arrive pas a corriger mon erreur qui est un OutOfBounds
	public static int[][] add_user2(int[][] R,int[] t){
		int[][] Newlist = new int[R.length+1][];
		for(int i = 0; i<R.length-1;i++){
			int[] temp = new int [R.length+1];
			int[] temptab = R[i];

			for(int k = 0;k<temp.length-2;k++){
				temp[k] = temptab[k];
			}
			temp[temp.length] = t[i];
			Newlist[i] = temp;
		}
		Newlist[R.length + 1] = t;

		return Newlist;
	}


	// Je n'arrive pas a corriger mon erreur qui est un OutOfBounds
	public static int[][] add_user(int[][] R,int[] t){
		int longueur = R.length+1;
		int[][] Newlist = new int [longueur][];
		for(int i = 0; i< R.length-1;i++){
			Newlist[i] = R[i];
		}
		Newlist[longueur-1] = t;

		for (int k =0; k< t.length-2;k++){
			if (t[k]==0){
				Newlist[k][longueur-1] = 0;
			}
			else{
				Newlist[k][longueur-1] = 1;
			}
		}
		return Newlist;

	}


	public static String[] popularString (int[][] R){
		String[] top = new String [R.length];
		// Si c'est un tab de longueur 5
		String[] name = {"Arhi","Belerik","Camille","Didier","Emirhan"} ;

		//Je ne comprend pas pourquoi ca ne renvoit pas la meme chose que dans le popular
		int[] classement = popular(R);
		System.out.println(classement);

		for(int l=0 ; l < classement.length; l++){
			top[l] = name [classement[l]];

		} 
		return top;
	}
	

	
	public static void Wow (String[] l){
		for(int i = 0; i< l.length ;i++){
			System.out.print(l[i]+" ");
		}
		}



		//Exercice 5 
		

		// Je n'arrive pas a corriger mon erreur qui est un OutOfBounds
		public static int[] ajoutTab (int[] R, int a){
			int[] NewTab = new int[R.length+1];
			for(int i = 0; i< R.length;i++){
				NewTab[i] = R[i];
			}
			NewTab[R.length] = a;
			return NewTab;
		}


		public static int[] invite(int[][] R,int a) {
			int[] amiA = friends(R , a); //Les amis de A
			int[] amiDeA = new int[0]; //Les amis d'amis de A
			int[] tabf = new int[0]; // La table que je renvoie a la fin avec les amis et les amis amis de A

			//Je mes dans ma taff tous les amis de A
			for(int z = 0; z<amiA.length;z++){
				if(amiA[z]==1){
					tabf = ajoutTab(tabf, z);
				}
			}
			//Je parcours les amis de A pour voir avec qui ils sont amis
			for(int i = 1; i<R.length -1 ;i++){
				if (amiA[i] == 1){
					//Si A a un ami alors on va parcourir son reseau d'ami
					amiDeA = R[i];
					for(int k = 0; k<amiDeA.length -1 ;k++){
						if (amiDeA[k] == 1 && amiDeA[k] != a){
							// On regarde si le mot est deja present si il est present alors "Present" = true
							boolean present = false; 
							
							
							for(int Parcourtabf = 0; Parcourtabf< amiDeA.length -1; Parcourtabf++){	
								if (tabf[k] == amiDeA[k] ){
									present = true;
								}
							}
							// Si il n'est pas présent alors on le rajoute dans la tabf
						if (present == false){
							tabf = ajoutTab(tabf,k);
						}
					}

					}
				
				}
			}
			return tabf;
			}



			public static int[] strict_invite(int[][] R, int a){
				// Je regarde qui sont amis avec A 
				int[] position = friends(R,a); //La ou il y a des amis
				int PlusDe = 0; // Un compteur
				int[] AmiDeA = new int [0]; //Les listes dans R qu'on va comparer avec 'position'
				int[] tabf = new int[0]; // La tab qu'on renvoit a la fin

				// Je compare la position des amis de a
				for(int i = 0; i< R.length; i++){
					AmiDeA = R[0];
					PlusDe = 0;
					for(int k =0; k<position.length;k++){
						// Si il est ami avec un ami de A et different de sa position alors on rajoute au compteur PlusDe 1
						if(AmiDeA[position[k]]==1 && AmiDeA[position[k]]!=k);
						PlusDe += 1;
						
						}
				// On regarde si PlusDe  est superieur ou egal a 2, si c'est le cas on le rajouyte au tabf 
				if(PlusDe <= 2){
					tabf = ajoutTab(tabf,i);					
					}
					
				}

				return tabf;

			}

			public static String[] strict_inviteString(int[][] R, int a){
				// Un tab de longueur 5
				String[] name = {"Arhi","Belerik","Camille","Didier","Emirhan"} ;
				int[] qui = strict_invite(R, a);

				String[] invite = new String [qui.length];

				for(int l=0 ; l < invite.length; l++){
					invite[l] = name [qui[l]];
				}
				return invite;
		
			}


	public static void main (String[] args){

//	int[][] tab = {{1, 2, 3}, {4, 5}, {6}};
//	printArrayOfArrays(tab);




//	rowSums(tab);




	int[][] tabObtenu = createGraph(5);
	printArrayOfArrays(tabObtenu);
	System.out.println("\n");


//	int entier= friends_nbr(tabObtenu, 2);
//	System.out.println(entier);


//	int[] ami = friends(tabObtenu, 2);
//	printArray(ami);
//	System.out.println("\n");


//	int[] stars = popular(tabObtenu);
//	printArray(stars);
//	System.out.println("\n");
	

// 	int[]commun = common_friends(tabObtenu, 0,1);
//	printArray(commun);
  

//	int[] NewF = {1,0,1,1,0,0};
//	int[][]TvDevenirMonCopain = add_user(tabObtenu, NewF);
//	printArrayOfArrays(TvDevenirMonCopain);


//	String[] Best = popularString(tabObtenu);
//	Wow(Best);
//	System.out.println("\n");





//	int[] reseaux = invite(tabObtenu,1);
//	printArray(reseaux);
	System.out.println("\n");


	int[] demande = strict_invite(tabObtenu,1);
	printArray(demande);
	System.out.println("\n");

	String[] demandeString = strict_inviteString(tabObtenu,1);
	Wow(demandeString);
	}
}
