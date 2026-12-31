public class TLS {

    static int nbsol;

    //*********************************
    // tous les sous-ensembles

    static void TLS(int[] E, Boolean [] Sol, int k) {
	if (k==E.length) {
	    System.out.print("Un sous-ensemble :");
	    afficheSE(E,Sol);
	    nbsol++;
	}
	else {
	    Sol[k]=true;
	    TLS(E,Sol,k+1);
	    Sol[k]=false;
	    TLS(E,Sol,k+1);
	}
    }


 
    static void afficheSE(int[] e,Boolean[] s) {
	for (int i=0;i<e.length;i++) 
	    if (s[i])
		System.out.print(e[i]+" ");
	System.out.println("");
    }

    public static void main(String[] args) {
		int[] E = {12,34,6,8,20};

	Boolean[] Sol = new Boolean[E.length]; 
	for (int i=0;i<Sol.length;i++)
	    Sol[i]=false;
	
	nbsol=0;

	TLS(E,Sol,0);
	System.out.println("Nb de solutions = "+nbsol);

    }

}