import java.util.Random;
public class RandomArray {
 static Random rand = new Random();

/* ************************************************************************** */
  

    //  QUESTION 1 
    // public static int[] createRandomArray(int n)
	

    // QUESTION 2
    //public static int[] minMaxAverage(int[] a)
    
 
    // QUESTION 3
    //public static int[] occurrences(int[] a)
  
    // QUESTION 4a
    //public static int[] countingSort(int[] a)
  
    // QUESTION 4b
    //public static void countingSort2(int[] a)


      /******************************************/
      /*     Fonctions auxiliaires              */
      /******************************************/
	
    public static boolean  intArrayEquals (int[] a, int[] b){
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
	
	//  QUESTION 1 
    public static int[] createRandomArray(int n)
	{
		int[] tab = new int[n];
		int temp = 0;
		for(int i = 0; i < n; i++)
		{
			temp = rand.nextInt(n);
			tab[i] = temp;
		}
		return tab;
	}
	
	// QUESTION 2
    public static int[] minMaxAverage(int[] a)
	{
		int[] result = new int[3];
		//trouver le minimum
		int min = a[0];
		for(int i = 0; i < a.length; i++)
		{
			if(a[i] < min)
			{
				min = a[i];
			}
		}
		
		//trouver le maximum
		int max = a[0];
		for(int i = 0; i < a.length; i++)
		{
			if(a[i] > max)
			{
				max = a[i];
			}
		}
		
		//trouver ce qui est apparament moyenne
		//pour ça, je vais faire un tableau triée de a, et je vais prendre l'élement au milieu
		/*
		int[] a_triee = new int[a.length];
		a_triee = a;
		int temp = a_triee[0];
		int index = 0;
		for(int i = 0; i < a_triee.length; i++)
		{
			temp = a_triee[i];
			index = i;
			for(int j = i; j < a_triee.length; j++)
			{
				if(a_triee[j] < temp)
				{
					temp = a_triee[j];
					index = j;
				}
			}
			int temp2 = a_triee[i];
			a_triee[i] = temp;
			a_triee[index] = temp2;
			
		}
		
		
		result[2] = a_triee[a_triee.length/2];
		*/
		
		result[0] = min;
		result[1] = max;
		
		int somme = 0;
		for(int i = 0; i < a.length; i++)
		{
			somme += a[i];
		}
		result[2] = somme/a.length;
		
		return result;
	}
	
	// QUESTION 3
    public static int[] occurrences(int[] a)
	{
		int[] result = new int[a.length];
		int counter = 0;
		for(int i = 0; i < a.length; i++)
		{
			counter = 0;
			for(int j = 0; j < a.length; j++)
			{
				if(a[j] == i)
				{
					counter++;
				}
			}
			result[i] = counter;
		}
		return result;
	}
	
	
	// QUESTION 4b
    public static int[] countingSort(int[] a)
	{
		int[] temp_tab_a = new int[a.length];
		temp_tab_a = occurrences(a);
		int somme_de_tab = 0;
		for(int i = 0; i < temp_tab_a.length; i++)
		{
			somme_de_tab += temp_tab_a[i];
		}
		int[] newtab = new int[somme_de_tab];
		int newtab_index = 0;
		for(int i = 0;i < temp_tab_a.length; i++)
		{
			if(temp_tab_a[i] > 0)
			{
				for(int j = 0; j < temp_tab_a[i]; j++)
				{
					newtab[newtab_index] = i;
					newtab_index++;
				}
			}
		}
		return newtab;
	}
	
	public static void countingSort2(int[] a)
	{
		a = occurrences(a);
		int somme_de_tab = 0;
		for(int i = 0; i < a.length; i++)
		{
			somme_de_tab += a[i];
		}
		int[] newtab = new int[somme_de_tab];
		int newtab_index = 0;
		for(int i = 0;i < a.length; i++)
		{
			if(a[i] > 0)
			{
				for(int j = 0; j < a[i]; j++)
				{
					newtab[newtab_index] = i;
					newtab_index++;
				}
			}
		}
		a = new int[newtab.length];
		a = newtab;
		printIntArray(a);
	}
	
	
    public static void main(String[] args)
	{
		/*
		System.out.println("Entrez un entier positif (la taille du tableau):");
		int n = Integer.parseInt(System.console().readLine());
		int[] a = createRandomArray(n);	
		printIntArray(a);
		printIntArray(minMaxAverage(a));
		printIntArray(occurrences(a));
		countingSort2(occurrences(a));
		printIntArray(a);
		*/
		int[] a = createRandomArray(100);
		int[] b = countingSort(a);
		countingSort2(a);
		System.out.println(intArrayEquals(a,b));
		printIntArray(a);
		printIntArray(b);

    }
}
