class Partiel2018 {
	public static void main ( String [] a ){
		int [][] s = new int [3][2] ,
		t ={{2 ,7 ,3} ,{1 ,9} ,{8 ,4 ,6 ,5}};
		s [ t [1][0]]= t [0];
		s [0]= t [ s [1][0]];
		t [ s [1][0]]= t [1];
		t [ t [1][0]]= s [0];
		int [][] h ={{1 ,2} ,{3}} ,
		k ={{4} ,{5 ,6}};
		f ( h [0][0] , k [1][1]);
		f ( h [1] , k );
		f (h , k [1]);
		f (k , h [1]);
	}

	static void f ( int x , int y ){
		x = y ;
	}
	static void f ( int [][] y , int [] x ){
		y [0]= x ;
	}
	static void f ( int [] x , int [][] y ){
		x = y [0];
	}
}
