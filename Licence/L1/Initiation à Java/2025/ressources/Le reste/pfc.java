import java.util.Random;

public class pfc
{
    static  Random  rand = new  Random ();
    public  static  int  randRange (int a, int b) {
        return (rand.nextInt(b-a) + a);
    }


    public static String tirage()
    {
        int n = randRange (0, 4);
        switch(n)
        {
            case 0 : return "Pierre";
            case 1 : return "Feuille";
            case 2 : return "Ciseaux";
            case 3 : return "Lezard";
            case 4 : return "Spock";
            default : return "Unknown";
        }
    }

    public static String tirage2(char jouepargagnant)
    {
        //System.out.print(2);
        //System.out.println(jouepargagnant);
        int n = 0;
        //Au cas d'egalite ou au debut, on choisit au hazard.
        if(jouepargagnant == 'r'){
            n = randRange (0, 4);
            switch(n)
            {
                case 0 : return "Pierre";
                case 1 : return "Feuille";
                case 2 : return "Ciseaux";
                case 3 : return "Lezard";
                case 4 : return "Spock";
                default : return "Unknown";
            }
        }
        //sinon, on regarde au choix de gagnant et on choisit ce qui peut battre ce choix.
        else
        {
            n = randRange (0, 1);
            switch(jouepargagnant)
            {
                case 'P' : if(n == 0){return "Feuille";}else{return "Spock";}
                case 'F' : if(n == 0){return "Ciseaux";}else{return "Lezard";}
                case 'C' : if(n == 0){return "Spock";}else{return "Pierre";}
                case 'L' : if(n == 0){return "Ciseaux";}else{return "Pierre";}
                case 'S' : if(n == 0){return "Feuille";}else{return "Lezard";}
                default : return "Unknown";
            }
        }
    }

    public static String coupJoueur()
    {
        System.out.println("Entrez votre choix(Pierre, Feuille, Ciseaux, Lezard, Spock):");
        return System.console().readLine();

    }

    public static String uneManche()
    {
        String joueur = coupJoueur();
        String cpu = tirage();
        System.out.println("Le joueur joue " + joueur);
        System.out.println("CPU joue " + cpu);
        if(joueur.equals(cpu))
        {
            System.out.println("Egalite!");
            return "E";
        }
        else if((joueur.equals("Pierre") && cpu.equals("Ciseaux")) || (joueur.equals("Pierre") && cpu.equals("Lezard")) || 
        (joueur.equals("Ciseaux") && cpu.equals("Feuille")) || (joueur.equals("Ciseaux") && cpu.equals("Lezard")) || 
        (joueur.equals("Feuille") && cpu.equals("Pierre")) || (joueur.equals("Feuille") && cpu.equals("Spock")) ||
        (joueur.equals("Lezard") && cpu.equals("Feuille")) || (joueur.equals("Lezard") && cpu.equals("Spock")) || 
        (joueur.equals("Spock") && cpu.equals("Pierre")) || (joueur.equals("Spock") && cpu.equals("Ciseaux")))
        {
            System.out.println("Joueur gagne!");
            return "J";
        }
        else if((cpu.equals("Pierre") && joueur.equals("Ciseaux")) || (cpu.equals("Pierre") && joueur.equals("Lezard")) || 
        (cpu.equals("Ciseaux") && joueur.equals("Feuille")) || (cpu.equals("Ciseaux") && joueur.equals("Lezard")) || 
        (cpu.equals("Feuille") && joueur.equals("Pierre")) || (cpu.equals("Feuille") && joueur.equals("Spock")) ||
        (cpu.equals("Lezard") && joueur.equals("Feuille")) || (cpu.equals("Lezard") && joueur.equals("Spock")) || 
        (cpu.equals("Spock") && joueur.equals("Pierre")) || (cpu.equals("Spock") && joueur.equals("Ciseaux")))
        {
            System.out.println("CPU gagne!");
            return "O";
        }
        else
        {
            return "Bruh";
        }
        
    }

    public static String uneManche2(char jouepargagnant)
    {
        //System.out.print(1);
        //System.out.println(jouepargagnant);
        String joueur = coupJoueur();
        String cpu = tirage2(jouepargagnant);
        System.out.println("Le joueur joue " + joueur);
        System.out.println("CPU joue " + cpu);
        if(joueur.equals(cpu))
        {
            System.out.println("Egalite!");
            return "Er";
        }
        else if((joueur.equals("Pierre") && cpu.equals("Ciseaux")) || (joueur.equals("Pierre") && cpu.equals("Lezard")) || 
        (joueur.equals("Ciseaux") && cpu.equals("Feuille")) || (joueur.equals("Ciseaux") && cpu.equals("Lezard")) || 
        (joueur.equals("Feuille") && cpu.equals("Pierre")) || (joueur.equals("Feuille") && cpu.equals("Spock")) ||
        (joueur.equals("Lezard") && cpu.equals("Feuille")) || (joueur.equals("Lezard") && cpu.equals("Spock")) || 
        (joueur.equals("Spock") && cpu.equals("Pierre")) || (joueur.equals("Spock") && cpu.equals("Ciseaux")))
        {
            System.out.println("Joueur gagne!");
            return "J" + joueur.charAt(0);
        }
        else if((cpu.equals("Pierre") && joueur.equals("Ciseaux")) || (cpu.equals("Pierre") && joueur.equals("Lezard")) || 
        (cpu.equals("Ciseaux") && joueur.equals("Feuille")) || (cpu.equals("Ciseaux") && joueur.equals("Lezard")) || 
        (cpu.equals("Feuille") && joueur.equals("Pierre")) || (cpu.equals("Feuille") && joueur.equals("Spock")) ||
        (cpu.equals("Lezard") && joueur.equals("Feuille")) || (cpu.equals("Lezard") && joueur.equals("Spock")) || 
        (cpu.equals("Spock") && joueur.equals("Pierre")) || (cpu.equals("Spock") && joueur.equals("Ciseaux")))
        {
            System.out.println("CPU gagne!");
            return "O" + cpu.charAt(0);
        }
        else
        {
            return "Bruh";
        }
        
    }

    public static String chifoumi2(int n)
    {
        String jeu = "";
        String m = "Br";
        char mch = 'A';
        int j = 0;
        int o = 0;

        while(j < n && o < n)
        {
            System.out.println(m);
            m = uneManche2(m.charAt(1));
            mch = m.charAt(0);
            if (mch == 'J')
            {
                j++;
            }
            else if (mch == 'O')
            {
                o++;
            }
            System.out.println();
            jeu = jeu + mch;
        }

        System.out.println(j);
        System.out.println(o);
        if(j > o)
        {
            System.out.println("Joueur gagne le match!");
        }
        else if(o > j)
        {
            System.out.println("CPU gagne le match!");
        }
        else
        {
            System.out.println("Egalite! Fin du match!");
        }
        return jeu;
    }

    public static String chifoumi(int n)
    {
        String jeu = "";
        String m = "";
        int j = 0;
        int o = 0;

        for(int i = 0; i < n; i++)
        {
            m = uneManche();
            if (m.equals("J"))
            {
                j++;
            }
            else if (m.equals("O"))
            {
                o++;
            }
            System.out.println();
            jeu = jeu + m;
        }

        System.out.println(j);
        System.out.println(o);
        if(j > o)
        {
            System.out.println("Joueur gagne le match!");
        }
        else if(o > j)
        {
            System.out.println("CPU gagne le match!");
        }
        else
        {
            System.out.println("Egalite! Fin du match!");
        }
        return jeu;
    }

    public static void main(String []args)
    {
        String mn = "";
        System.out.println("Entrez nombre de victoires:");
        mn = System.console().readLine();
        System.out.println(chifoumi2(Integer.valueOf(mn)));
    }
}