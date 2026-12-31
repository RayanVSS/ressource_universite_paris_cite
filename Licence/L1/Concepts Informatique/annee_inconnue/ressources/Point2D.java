/**
 * Visualisez l'exécution de ce programme sur le site
 * http://pythontutor.com/java.html#mode=edit
 */
public class Point2D {
	public double x;
	public double y;

	public Point2D(double x, double y) {
		this.x = x;
		this.y = y;
	}

	/**
	 * Deuxième constructeur, possible grâce à la surcharge.
	 * Si on ne précise pas les coordonnées, le point "par défaut" sera l'origine (0,0).
	 */
	public Point2D() {
		this.x = 0;
		this.y = 0;
	}

	/**
	 * Méthode d'instance (pas de mot clé "static") :
	 * Il y a un argument implicite, de type Point2D, accessible par le mot clé "this".
	 */
	public void afficher() {
		System.out.println("(" + this.x + ", " + this.y + ")");
	}

	/**
	 * Méthode qui compare l'instance "this" avec un autre Point2D donné en argument.
	 */
	public boolean equals(Point2D a) {
		return this.x == a.x && this.y == a.y;
	}

	/*
	 * Méthode censée modifier le point p pour lui donner les coordonnées (7,7).
	 * Mais est-ce que ça va fonctionner ?
	 */
	public static void modifier1(Point2D p) {
		p = new Point2D(7, 7);
	}

	/*
	 * Méthode censée modifier le point p pour lui donner les coordonnées (7,7).
	 * Mais est-ce que ça va fonctionner ?
	 */
	public static void modifier2(Point2D p) {
		p.x = 7;
		p.y = 7;
	}

	public static void main(String[] args) {
		/**
		 * Des points à retenir !
		 * Les objets sont obtenus par l'instanciation d'une classe
		 * L'opérateur new permet d'obtenir une telle nouvelle instance
		 * Les objets java ne sont jamais manipulés directement, mais via des références
		 * Les objets résident toujours dans le tas
		 */

		/**
		 * Trois choses se produisent lorsqu'on exécute la ligne suivante :
		 * -- la déclaration de la variable a comme référence vers un objet de
		 *    type Point2D et l'allocation dans la pile d'un espace de stockage
		 *    de cette référence
		 * -- la création d'un objet de type Point2D dans le tas ayant pour
		 *    coordonnées (0,1).
		 * -- le lien entre la référence a et cet objet nouvellement créé.
		 */
		Point2D a = new Point2D(0, 1);

		/**
		 * La ligne suivante affiche une chaîne de la forme Point2D@d7160361
		 */
		System.out.println(a);

		/**
		 * Pour afficher le contenu du point a, on fait appel à la méthode afficher.
		 */
		a.afficher();

		/**
		 * On peut aussi utiliser les autres constructeurs de la classe
		 */
		Point2D b = new Point2D();
		b.afficher();

		/**
		 * On peut maintenant initialiser un tableau de points
		 */
		Point2D[] t = new Point2D[3];
		t[0] = a;
		t[1] = b;
		t[2] = new Point2D(2, 2);

		/**
		 * L'instruction ci-dessous imprime une chaîne de la forme [LPoint2D;@78308db1,
		 * -- [ indique que t est une référence à un tableau;
		 * -- le caractère L indique qu'il s'agit d'un tableau d'objets;
		 * -- Point2D est le type des objets du tableau;
		 * -- après le séparateur @, une représentation de l'adresse mémoire de l'objet.
		 */
		System.out.println(t);

		/**
		 * Comparaison avec == ou avec la méthode equals.
		 * Initialisons deux points d1 et d2 qui ont les mêmes coordonnées.
		 */
		Point2D d1 = new Point2D(3, 0);
		Point2D d2 = new Point2D(3, 0);
		d1.afficher();
		d2.afficher();

		/**
		 * On teste ici si les deux variables contiennent la même valeur.
		 * Mais l'opérateur == va comparer les adresses mémoire et rien de plus !
		 */
		System.out.println("Avec == : " + (d1 == d2)); // false

		/**
		 * Même si les points d1 et d2 ont les mêmes coordonnées, les deux objets
		 * sont différents.
		 * Si on veut vérifier l'équivalence des deux objets, il faut définir notre
		 * propre méthode equals.
		 */
		System.out.println("Avec equals : " + d1.equals(d2)); // true

		/**
		 * Observez maintenant les deux méthodes "modifier1" et "modifier2".
		 * Laquelle va fonctionner d'après vous ?
		 * Cf la section "appel par valeurs" dans le cours !
		 */
		modifier1(d1);
		d1.afficher();

		modifier2(d2);
		d2.afficher();
	}
}
