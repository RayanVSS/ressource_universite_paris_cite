public class ArbreEx3 
{
    private Noeud racine;

    private Arbre(Noeud n) 
	{
        racine = n;
    }

    public static Arbre build(int[] etiq, int[] fg, int[] fd) 
	{
        // Question 2 − Detection d’erreurs evidentes ou d’arbre vide
        // ...

        // Question 3 − Creation des noeuds
        int nbNoeud = ...;
        Noeud[] all = new Noeud[nbNoeud];
        // ...

        // Question 4 − Recherche de la racine + detection d’erreur
        boolean[] estFils = new boolean[nbNoeud];
        for (int i = 0; i < nbNoeud; i++)
            estFils[i] = false;
        // ...
    }
}
