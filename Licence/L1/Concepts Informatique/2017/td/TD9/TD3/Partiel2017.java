class Partiel2017 {
	public static void main ( String [] a ){
		int [][] u = 
		{{7 ,4 ,8},
		{1 ,9 ,5},
		{2 ,3 ,6}};
		System . out . println ( u [1][1]);
		c ( u );
		System . out . println ( u [1][1]);
		c ( u [1]);
		System . out . println ( u [1][1]);
	}
	static void c ( int [] u ){
		int x = u [0];
		u [0] = u [1];
		u [1] = u [2];
		u [2] = x ;
	}

	static void c ( int [][] u ){
		int [] x = u [0];
		u [0] = u [1];
		u [1] = u [2];
		u [2] = x ;
	}
}
