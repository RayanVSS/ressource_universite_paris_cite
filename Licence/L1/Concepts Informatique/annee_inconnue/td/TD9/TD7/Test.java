class Test{
	public static void main(String args[])
	{
		Bloc b1 = new BlocF(2, 7);
		//BlocF b2 = new Bloc(2);//Test.java:5: error: incompatible types: Bloc cannot be converted to BlocF
		BlocF b3 = (BlocF)b1;
		//BlocR b4 = (BlocR)b1;//Exception in thread "main" java.lang.ClassCastException: class BlocF cannot be cast to class BlocR (BlocF and BlocR are in unnamed module of loader 'app')
	}
}