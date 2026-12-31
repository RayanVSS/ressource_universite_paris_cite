public class SEV {

    static int nbsol;
    static int nbe;

    //*********************************
    // subset-sum 

    static void SEV(int[] E, int objectif, Boolean [] Sol, int V, int k) {
	if (V==objectif) {   // bingo 
	    System.out.print("Une solution :");
	    afficheSE(E,Sol);
	    nbsol++;
	}
	else 
	    if (k==E.length  || V>objectif) { // on s'arrete, ca ne marche pas ! 
		nbe++;
	    }
	    else {  // on continue a` progresser...
		Sol[k]=true;
		SEV(E,objectif,Sol,V+E[k],k+1);
		Sol[k]=false;
		SEV(E,objectif,Sol,V,k+1);
	    }
    }


    //*********************************

    static void afficheSE(int[] e,Boolean[] s) {
	for (int i=0;i<e.length;i++) 
	    if (s[i])
		System.out.print(e[i]+" ");
	System.out.println("");
    }

    public static void main(String[] args) {
		int[] E = {12,34,6,8,20};
	//	int[] E = {2,1,3,2,8,5,4,10,4,50,20,100,20,200,50,500};

	Boolean[] Sol = new Boolean[E.length]; 
	for (int i=0;i<Sol.length;i++)
	    Sol[i]=false;
	
	nbsol=0;
	nbe=0;

	// SEV(E,106,Sol,0,0);
	SEV(E,40,Sol,0,0);

	System.out.println("Nb solutions = "+nbsol);
	System.out.println("Nb de retours (echecs) = "+nbe);


    }

}