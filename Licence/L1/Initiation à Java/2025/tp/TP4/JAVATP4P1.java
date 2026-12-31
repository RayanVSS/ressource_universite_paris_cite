public class JAVATP4P1 {


    //Hors sujet
    public static void affichage(int[] x){
	for(int i = 0; i< x.length;i++){
	    System.out.print(x[i]+ " ");
	}
	System.out.println();
    }
	    

    //Exo 1/1
    
	public static boolean search (int[] tab, int x){
        boolean renvoie = false;
        for (int i = 0; i < tab.length; i++){
            if (tab[i] == x){
                renvoie = true;
            }
        }
        return renvoie;
	}
    
	      
		
    //Exo 1/2
    
    public static int[] union (int[] tab1 , int[] tab2){
        // etape 1 , determiner la longeur et les repetitions (diffs)
        int longueur = tab1.length + tab2.length;
        int diff = 0;
            // comparer avec les tableaux
            for(int i = 0; i< tab1.length; i++){
                // for every value in tab1
                for( int e =0; e< tab2.length; e++){
                    if(tab1[i] == tab2[e]){
                        diff += 1;
                    }
                }
            }

            int longeurfinale = longueur - diff;
            int[] arr = new int[longeurfinale]; 

            // etape 2, rajouter des elements a la liste
            int[] rep = new int[diff];
            int counter = 0 ;
            for (int j = 0; j < tab1.length; j++){
                for(int t = 0; t < tab2.length; t++){
                    if ( tab1[j] == tab2[t]){
                        rep[counter] = tab1[j];
                        counter += 1;
                    }
                }
            }


            for ( int u = 0 ; u < tab1.length ; u++){
                arr[u] = tab1[u];
            }
            boolean add = true;
            for ( int s = 0; s < tab2.length; s ++){
                for(int r = 0; r < rep.length ; r++){
                    if(tab2[s] == rep[r]){
                        add = false;
                    }
                }
                if (add){
                    arr[tab1.length + s -1] = tab2[s];
                }else{
                    add = true;
                }
            }

	    return (arr);
    }

    
    //Exercice 3
	
    public static int[] fib (int tour){
	// On rajoute directement les 2 premiers élements dans tab
	int rep = tour;
	int f1 = 0;
	int f2 = 1;
	int[] tab = new int[tour];
	tab[0] = f1;
	tab[1] = f2;
	// on met i a 2 car on a deja les elements 0 et 1
	for(int i=2; i<rep; i++){
	    //comme l'un des deux est toujours plus grand/egal a l'aautre alors on donne au plus petit
	    if(f1<= f2){
		f1=f1+f2;
		tab[i] = f1;
	    } else{
		f2=f1+f2;
		tab[i] = f2;
		    }
	}
	return tab;
    }

    //Exercice 5
    
    // Sur le 2eme fichier
    
		
	    
    


public static void main(String[] args){
    int[] lis= {1,5,4,9,7};
    int[] los= {5,6,0,7,9};
    
    System.out.println(search (lis ,9));
    affichage(union(lis,los));
    affichage(fib(10));



  }
}
