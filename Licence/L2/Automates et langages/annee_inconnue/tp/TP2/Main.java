import java.util.HashSet;
import java.util.Set;

public class Main{

    public static void testAutomate0(){
	Etat[] etats = new Etat[3];
	etats[0] = new Etat(0,false);
	etats[1] = new Etat(1,false);
	etats[2] = new Etat(2,true);
	etats[0].ajouteTransition('a', etats[1]);
	etats[0].ajouteTransition('a', etats[2]);
	etats[1].ajouteTransition('a', etats[1]);
	etats[1].ajouteTransition('c', etats[1]);
	etats[1].ajouteTransition('b', etats[2]);
	Automate a = new Automate(etats[0]);
	System.out.println(a);

	String s = "aaab";
	System.out.println("Mot " + s + " accepté ? " + a.accepte(s));

	Set<Etat> s1 = new HashSet<Etat>();
	s1.add(etats[0]);
	Set<Etat> s2 = new HashSet<Etat>();
	s2.add(etats[1]);
	s2.add(etats[2]);
	Set<Etat> s3 = new HashSet<Etat>();
	s3.add(etats[2]);
	s3.add(etats[1]);
	s3.add(etats[2]);

	System.out.println(" s1 == s2 ? " + s1.equals(s2));
	System.out.println(" s2 == s3 ? " + s2.equals(s3));
    }

    public static void testAutomate1(){
		Etat[] etats = new Etat[11];
		for(int i = 0; i < etats.length-1 ; i++){
			etats[i] = new Etat( i,false);
		}
		etats[10] = new Etat(10,true);

		etats[0].ajouteTransition('a', etats[0]);
		etats[0].ajouteTransition('b', etats[0]);
		etats[0].ajouteTransition('a', etats[1]);
		for(int y = 1; y < etats.length-1 ; y++){
			etats[y].ajouteTransition('a', etats[y+1]);
			etats[y].ajouteTransition('b', etats[y+1]);
		}
		Automate a = new Automate(etats[0]);
		System.out.println(a);
		System.out.println(a.nombreTransitions());
		System.out.println(a.alphabet());

	}

    public static void testAutomate2(){
		Etat[] etats = new Etat[31];
		for(int i = 0; i < etats.length-1 ; i++){
			etats[i] = new Etat( i,false);
		}
		etats[30] = new Etat(30,true);

		for(int y = 0; y < etats.length -1; y++){
			etats[y].ajouteTransition('a', etats[y]);
			etats[y].ajouteTransition('b', etats[y]);
			etats[y].ajouteTransition('a', etats[y+1]);
			etats[y].ajouteTransition('b', etats[y+1]);
		}
			etats[30].ajouteTransition('a', etats[30]);
			etats[30].ajouteTransition('b', etats[30]);

		Automate a = new Automate(etats[0]);
		System.out.println(a);
		System.out.println(a.nombreTransitions());
		System.out.println(a.alphabet());
	}

    public static void main(String[] args){
	//testAutomate0();
	//testAutomate1();
	testAutomate2();
    }
}
