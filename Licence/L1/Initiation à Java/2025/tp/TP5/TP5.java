import java.lang.Math;
public class TP5
{
	//Les fonctions pour afficher des trucs
	public static void prints(String s)
    {
        System.out.println(s);
    }
	
	public static void printi(int n)
    {
        System.out.println(n);
    }
	
	public static void printb(boolean b)
    {
        System.out.println(b);
    }
	
	//Exercice 1
	public static void printArray(int[] tab){
        System.out.print("{");
        for (int i = 0; i<tab.length;i++)
		{
            System.out.print(tab[i]);
			if (i != tab.length - 1)
			{
				System.out.print(", ");
			}
        }
        System.out.print("}");
        System.out.println();
	}
	public static void printArrays(String[] tab){
        System.out.print("{");
        for (int i = 0; i<tab.length;i++)
		{
            System.out.print(tab[i]);
			if (i != tab.length - 1)
			{
				System.out.print(", ");
			}
        }
        System.out.print("}");
        System.out.println();
	}
	public static void printArrayOfArrays_enmieux(int[][] tab){
		int len_globale = tab.length;

		System.out.print("{");
		System.out.println();
		for (int i = 0;i<len_globale;i++)
		{
			System.out.print(" " + i + "- ");
			printArray(tab[i]);
		}
		System.out.print("}");
		System.out.println();
	}
	
	//Exercice 2
	public static int[] rowSums(int[][] tab)
	{
		int[] res = new int[tab.length];
		int somme = 0;
		for(int i = 0; i < tab.length; i++)
		{
			somme = 0;
			for(int j = 0; j < tab[i].length; j++)
			{
				somme += tab[i][j];
			}
		res[i] = somme;
		}
		return res;
	}
	
	//Exercice 3
	public static int[][] pascal(int num)
	{
		int[][] res = new int[num][];
		for(int n = 0; n < num; n++)
		{
			res[n] = new int[n + 1];
			for(int k = 0; k <= n; k++)
			{
				if(n == k || k == 0)
				{
					res[n][k] = 1;
				}
				else
				{
					res[n][k] = res[n-1][k-1] + res[n-1][k];
				}
			}
		}
		return res;
	}
	
	
	//Exercice 4
	public static int[][] CreateGraph (int n)
	{
		int[][] res = new int[n][n];
		double randomnum = Math.random();
		for(int i = 0; i < n; i++)
		{
			for(int j = 0; j < n; j++)
			{
				randomnum = Math.random();
				if(randomnum >= 0.9 && i != j)
				{
					res[i][j] = 1;
				}
				else
				{
					res[i][j] = 0;
				}
			}
		}
		for(int i = 0; i < n; i++)
		{
			for(int j = 0; j < n; j++)
			{
				if(res[i][j] == 1)
				{
					res[j][i] = 1;
				}
			}
		}
		return res;
	}

	public static int friends_nbr (int [] [] R, int a)
	{
		int res = 0;
		for(int i = 0; i < R[a].length; i++)
		{
			if(R[a][i] == 1)
			{
				res++;
			}
		}
		return res;
	}

	public static int[] friends (int[][] R, int a)
	{
		int[] res = new int[R.length];
		for(int i = 0; i < R[a].length; i++)
		{
			if(R[a][i] == 1)
			{
				res[a] = 1;
			}
			else
			{
				res[a] = 0;
			}
		}
		return res;
	}
	
	public static int[] popular (int[][] R)
	{
		int[] tab_index = new int[R.length];//tab pour les indexes des personnages
		int[] tab_n_amis = new int[R.length];//tab pour nombre d'amis
		int plus_grand_index = 0;
		int temp = 0;
		for(int i = 0; i < tab_index.length; i++)//je remplis mon tab d'index
		{
			tab_index[i] = i;
		}
		for(int i = 0; i < tab_n_amis.length; i++)//je remplis mon tab de nombre des amis
		{
			tab_n_amis[i] = friends_nbr(R, i);
		}
		int i = 0;//on declare j ici comme on va l'utiliser dehors de boucle
		int j = 0;
		for(; i < tab_index.length; i++)//tri insertion
		{
			plus_grand_index = i;
			j = i;
			for(; j < tab_n_amis.length; j++)
			{
				if(tab_n_amis[j] > tab_n_amis[plus_grand_index])
				{
					plus_grand_index = j;
					
				}
			}
			if(j == tab_n_amis.length)
			{
				j = tab_n_amis.length - 1;
				
			}
			temp = tab_n_amis[i];
			tab_n_amis[i] = tab_n_amis[plus_grand_index];
			tab_n_amis[plus_grand_index] = temp;
			temp = tab_index[i];
			tab_index[i] = tab_index[plus_grand_index];
			tab_index[plus_grand_index] = temp;
		}
		return tab_index;
	}
	
	public static int[] common_friends (int[][] R,int a, int b)
	{
		int[] tab = new int[R.length];//apres il sera remplacé par amis_commun
		int compteur_pour_tab = 0;
		for(int i = 0; i < tab.length; i++)
		{
			if(R[a][i] == 1 && R[a][i] == R[b][i])
			{
				tab[compteur_pour_tab] = i;
				compteur_pour_tab++;
			}
		}
		int[] amis_commun = new int[compteur_pour_tab-1];
		for(int i = 0; i < amis_commun.length; i++)
		{
			amis_commun[i] = tab[i];
		}
		return amis_commun;
	}
	
	
	
	public static int[][] add_user(int[][] R,int[] t)
	{
		int[][] newR = new int[R.length+1][R.length+1];//on fait une copie de notre tableau avec un plus espace pour le nouveau utilisateur
		for(int i = 0; i < R.length; i++)
		{
			for(int j = 0; j < R.length-1; j++)
			{
				newR[i][j] = R[i][j];
			}
		}
		for(int i = 0; i < R.length; i++)//on ajoute le nouveau
		{
			newR[R.length][i] = t[i];
		}
		newR[R.length][R.length] = 0;
		for(int i = 0; i < R.length; i++)//on mit a jour chaque amis de t sur les autres utilisateurs
		{
			if(t[i] == 1)
			{
				newR[i][R.length] = 1;
			}
			
		}
		return newR;
	}
	
	public static int[] getRandomNewUser(int[][] R)
	{
		int[] res = new int[R.length];
		double randomnum = Math.random();
		for(int i = 0; i < R.length - 1; i++)
		{
			randomnum = Math.random();
				if(randomnum >= 0.9)
				{
					res[i] = 1;
				}
				else
				{
					res[i] = 0;
				}
		}
		return res;
	}
	
	public static String[] popular2 (int[][] R, String[] noms)
	{
		int[] tab_index = new int[R.length];//tab pour les indexes des personnages
		int[] tab_n_amis = new int[R.length];//tab pour nombre d'amis
		int plus_grand_index = 0;
		int temp = 0;
		String temp2 = "";
		for(int i = 0; i < tab_index.length; i++)//je remplis mon tab d'index
		{
			tab_index[i] = i;
		}
		for(int i = 0; i < tab_n_amis.length; i++)//je remplis mon tab de nombre des amis
		{
			tab_n_amis[i] = friends_nbr(R, i);
		}
		int i = 0;//on declare j ici comme on va l'utiliser dehors de boucle
		int j = 0;
		for(; i < tab_index.length; i++)//tri insertion
		{
			plus_grand_index = i;
			j = i;
			for(; j < tab_n_amis.length; j++)
			{
				if(tab_n_amis[j] > tab_n_amis[plus_grand_index])
				{
					plus_grand_index = j;
					
				}
			}
			if(j == tab_n_amis.length)
			{
				j = tab_n_amis.length - 1;
				
			}
			temp = tab_n_amis[i];
			tab_n_amis[i] = tab_n_amis[plus_grand_index];
			tab_n_amis[plus_grand_index] = temp;
			temp = tab_index[i];
			tab_index[i] = tab_index[plus_grand_index];
			tab_index[plus_grand_index] = temp;
			temp2 = noms[i];
			noms[i] = noms[plus_grand_index];
			noms[plus_grand_index] = temp2;
		}
		return noms;
	}
	
	
	
	
	//Exercice 5
	//1-)
	public static int[] distinct(int[] tab)//pas utilisé, car exists et append sont asses bien
	{
		int compteur = 0;//pour trouver combien de memes elements existent
		
		for(int i = 0; i < tab.length; i++)
		{
			for(int j = i; j < tab.length; j++)
			{
				if(tab[i] == tab[j] && j != i)
				{
					compteur++;
					tab[j] = -1;//je le change avec -1 car il n'existe pas utilisateur numero -1
				}
			}
		}
		printi(tab.length);
		printi(compteur);
		int[] res = new int[tab.length - compteur];
		compteur = 0;//index de res
		for(int i = 0; i < tab.length; i++)
		{
			if(tab[i] != -1)
			{
				res[compteur] = tab[i];
				compteur++;
			}
		}
		return res;
	}
	
	
	public static int[] append(int[] tab,int e)//pour ajouter un element a un tableau. Oui ce n'est pas vraiment optimisé.
	{
		int[] res = new int[tab.length+1];
		for(int i = 0; i < tab.length; i++)
		{
			res[i] = tab[i];
		}
		res[tab.length] = e;
		return res;
	}
	
	
	public static int[] friends_numbers(int[][] R, int a)//pour avoir les indexes des amis
	{
		int[] res = new int[0];
		for(int i = 0; i < R.length; i++)
		{
			if(R[a][i] == 1)
			{
				res = append(res, i);
			}
		}
		return res;
	}
	
	public static boolean exists(int[] tab, int a)//pour voir si un element existe dans un tableau
	{
		for(int i = 0; i < tab.length; i++)
		{
			if(tab[i] == a)
			{
				return true;
			}
		}
		return false;
	}
	
	public static int[] invite(int[][] R,int a)
	{
		int[] res = friends_numbers(R, a);
		int[] temp = new int[R.length];
		
		int longueur = res.length;//je le defini ici car sinon le boucle ne va pas arreter au bon temps
		for(int i = 0; i < longueur; i++)//on parcours les amis des amis de a
		{
			temp = friends_numbers(R, res[i]);
			for(int j = 0; j < temp.length; j++)
			{
				if(!exists(res, temp[j]) && a != temp[j])
				{
					res = append(res, temp[j]);
				}
			}
		}
		return res;
	}
	
	//2-)
	public static int how_many_exists(int[] tab1, int[] tab2)//pour voir si un element existe dans un tableau
	{
		int compteur = 0;
		for(int i = 0; i < tab1.length; i++)
		{
			for(int j = 0; j < tab2.length; j++)
			{
				if(tab1[i] == tab2[j])
				{
					compteur++;
				}
			}
		}
		return compteur;
	}
	public static int[] strict_invite(int[][] R, int a)
	{
		int[] res = invite(R, a);
		int[] temp = new int[0];
		int[] vrai_res = new int[0];//on va retourner ce tableau
		
		int n_amis = 0;
		int[] amis_de_a = friends_numbers(R, a);//c'est pour optimiser un peu le code, pour le ne pas calculer encore et encore
		for(int i = 0; i < res.length; i++)//on parcours les amis des amis de a
		{
			temp = friends_numbers(R, res[i]);
			n_amis = how_many_exists(amis_de_a, temp);
			if(n_amis > 1)//si cest le cas, on peut l'ajouter
			{
				vrai_res = append(vrai_res, res[i]);
			}
		}
		return vrai_res;
	}
	
	//3-)
	public static String[] appends(String[] tab, String e)//pour ajouter un element a un tableau. Oui ce n'est pas vraiment optimisé.
	{
		String[] res = new String[tab.length+1];
		for(int i = 0; i < tab.length; i++)
		{
			res[i] = tab[i];
		}
		res[tab.length] = e;
		return res;
	}
	
	public static String[] strict_invite2(int[][] R, int a, String[] noms)
	{
		int[] res = strict_invite(R, a);//pour avoir directement la liste des invités
		
		String[] vrai_res = new String[0];
		for(int i = 0; i < res.length; i++)
		{
			vrai_res = appends(vrai_res, noms[res[i]]);
		}
		return vrai_res;
	}
	
	public static void main(String []args)
	{
		int[][] tab1 = new int[3][];
		tab1[0] = new int[3];
		tab1[1] = new int[2];
		tab1[2] = new int[1];
		tab1[0][0] = 1;
		tab1[0][1] = 2;
		tab1[0][2] = 3;
		tab1[1][0] = 4;
		tab1[1][1] = 5;
		tab1[2][0] = 6;
		//printArrayOfArrays_enmieux(tab1);
		//printArray(rowSums(tab1));
		//printArrayOfArrays_enmieux(pascal(5));
		
		int[][] Reseau1 =  CreateGraph (10);
		String[] noms = {"Chana Knapp",  "Kayle Crain",  "Bailee Baez",  "Corinne Goss",  "Litzy Lugo",  "Quincy Farris",  "Nyla Galbraith",  "Carli Clement",  "Rachael Broderick",  "Samson Melvin",  "Kalli Minton",  "Rickey Lowry",  "Gilberto Levy",  "Evan Estrella",  "Krystal Morse",  "Hadley Rourke",  "Francis Wahl",  "David Kim",  "Catherine Spann",  "Jesse Albert",  "Kenzie Redmond",  "Aidan Aaron",  "Long Bivens",  "Miracle Lester",  "Bruno Sabo",  "Amara Osorio",  "Prince Medrano",  "Eddy Gillette",  "Justyn Brinson",  "Rosalie Dixon",  "Valentina Pollack",  "Stone Daniels",  "Janine Upchurch",  "Christiana McClellan",  "Andie Greer",  "Destin Eller",  "Harmony Corey",  "Paige Madden",  "Darrin Saldivar",  "Herman Blocker",  "Jazlynn Orr",  "Trevon Doyle",  "Nathan Rios",  "Kyree Steiner",  "Ismael Hawks",  "Beth Vigil",  "Jaylene McCabe",  "Elsa Hoskins",  "Jerry Avila",  "Jeniffer Rees",  "Enrique Ricks",  "Blanca Keefe",  "Luis Higgs",  "Victoria Crain",  "Breonna Washburn",  "Simran Brinkley",  "Jackie Schaffer",  "Quinten Hwang",  "Faith Skidmore",  "Emery Woodard",  "Dakota Arrington",  "Destin Gough",  "Keven Stump",  "Dorian Stanfield",  "Christine Merrill",  "Isaac Whipple",  "Danielle Guillory",  "Dangelo Cruz",  "Naomi Whiteside",  "Elana Salazar",  "Irving Bratton",  "Jailene Keefe",  "Dakota Wimberly",  "Haden Dix",  "Marguerite Easton",  "Hana Beal",  "Ralph Fagan",  "Phoenix Devore",  "Reynaldo Armenta",  "Jair Burks",  "Desean Lambert",  "Pamela Ruth",  "Michael Shah",  "Nicolle Morrell",  "Keyshawn Mixon",  "Ameer Burger",  "Maranda Mancini",  "Marguerite Stanford",  "Willie Parsons",  "Jarred Higgs",  "Debra Adam",  "Lara Munguia",  "Kiarra Hollis",  "Josue Teague",  "Cory Razo",  "Nigel Barbee",  "Leslie Florence",  "Karime Cuevas",  "Jadon Hanley",  "April Jerome"};
		//Reseau1[5][1] = 1;
		//Reseau1[1][5] = 1;
		printArrayOfArrays_enmieux(Reseau1);
		//printi(friends_nbr (Reseau1, 5));
		//printArray(popular (Reseau1));
		//printArray(common_friends(Reseau1, 1, 5));
		//int[] new_user = getRandomNewUser(Reseau1);
		//printArray(new_user);
		//printArrayOfArrays_enmieux(add_user(Reseau1, new_user));
		//printArray(friends_numbers(Reseau1, 0));
		//printArray(invite(Reseau1, 0));
		printArray(strict_invite(Reseau1, 0));
		printArrays(strict_invite2(Reseau1, 0, noms));
		
	}
}