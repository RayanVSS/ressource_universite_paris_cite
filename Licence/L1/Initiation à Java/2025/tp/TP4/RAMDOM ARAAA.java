import java.util.Random;
public class RandomArray {
static Random rand = new Random();

/* ************************************************************************** */
  

    //  QUESTION 1 
    public static int[] createRandomArray(int n){
	int[] tab = new int[n];
	for(int t = 0; t< tab.length; t++){
	    tab[t]= rand.nextInt(n);}
	    
	return tab;
    }
	

    // QUESTION 2
     public static int[] minMaxAverage(int[] a){
	 int grand = a[0];
	 int petit = a[0];
	 int moyenne = 0;
	 int[] tab = new int[3];
	 
	 for(int i = 0; i<a.length; i++){
	     if (petit >= a[i]){
		 petit = a[i];
	     }else{
		 if(grand <= a[i]){
		     grand = a[i];}
	     }
	     moyenne = moyenne + a[i];
	 }
	 moyenne = moyenne/a.length;
	 tab[0] = petit;
	 tab[1] = grand;
	 tab[2] = moyenne;
	 return tab;
     }
	 
    
    // QUESTION 3
    public static int[] occurrences(int[] a){
	
	int taille = 1+(minMaxAverage(a))[1];
	int[] tab = new int[taille];
	for(int i=0; i<tab.length;i++){
	    for(int z=0; z<a.length;z++){
		if(i == a[z]){
		    tab[i] += 1;
				}
	    	}
		}
	return tab;
    }
		    
  
    // QUESTION 4a
    public static int[] countingSort(int[] a){
	int[]b =  occurrences(a);
	int taillef = 0;
	for(int i = 0; i< b.length;i++){
	    taillef = taillef + b[i];}

	int Nombre = 0;
	int OuOnEst = 0;
	int[]tab = new int [taillef];
	for(int k= 0; k<b.length;k++){
	    int nombreRep = b[k];
	    while (nombreRep != 0){
		tab[OuOnEst] = Nombre;
		OuOnEst += 1;
		nombreRep = nombreRep - 1;
	    	}
	    Nombre += 1;
		}
	return tab;
	}
		    

    // QUESTION 4b
    public static void countingSort2(int[] a){
	int[]b =  occurrences(a);
	int taillef = 0;
	for(int i = 0; i< b.length;i++){
	    taillef = taillef + b[i];}

	int Nombre = 0;
	int OuOnEst = 0;
	int[]tab = new int [taillef];
	for(int k= 0; k<b.length;k++){
	    int nombreRep = b[k];
	    while (nombreRep != 0){
		tab[OuOnEst] = Nombre;
		OuOnEst += 1;
		nombreRep = nombreRep - 1;
	    		}
	    Nombre += 1;
			}
		System.out.print('\n');
	for(int s = 0; s<tab.length;s++){
		System.out.print(tab[s]+ " ");
				}
		System.out.print('\n');
			}
    

      /******************************************/
      /*     Fonctions auxiliaires              */
      /******************************************/
	
    public static boolean intArrayEquals (int[] a, int[] b){
    	if (a.length!=b.length) {
	        return false;
		}
	    for (int i=0; i<a.length; i++){
	        if (a[i]!=b[i]){
	        	return false;
	        }
	    }
	    return true;
    }
  
    public static void printIntArray (int[] a){
	    for (int i = 0; i<a.length ; i++){
	        System.out.print(a[i] + " ");
	    }
	    System.out.println();
    }

    /* ********************************************************** */
    /*      Fonction Principale                                   */
    /* ********************************************************** */


    public static void main(String[] args){

    System.out.println("Entrez un entier positif (la taille du tableau):");
    int n = Integer.parseInt(System.console().readLine());
    int[] z = createRandomArray(n);
    printIntArray(z);
    
    printIntArray(minMaxAverage(createRandomArray(100)));

	int[] tab = createRandomArray(5);
    printIntArray(occurrences(tab));
	
    printIntArray(countingSort(tab));
    
    int[] a = createRandomArray(100);
    int[] b = countingSort(a);
    countingSort2(a);
    System.out.println(intArrayEquals(a,b));
    }


}
