class Controle {
	static int n = 5; // 0

	static public void f(int x, int y) {
		if (x % 2 == 0) { // 100 saut cond vers 102
			System.out.println(y); // 101 saut vers 104
		} else {
			f(x + 1, -y); // 102 saut vers 100, 103
		}
	} // 104

	public static void main(String[] args) {
		for (int i = 0; // 1
				i < n;  // 2 saut cond vers 7
				i++) {  // 5
			f(i, i); // 3 saut vers 100, 4
		} // 6 saut vers 2
	} // 7
}