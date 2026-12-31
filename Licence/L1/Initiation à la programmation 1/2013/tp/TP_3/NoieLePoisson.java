class NoieLePoisson {
    static boolean noieLePoisson1(){
		int x = 1;
		boolean val,res;
		if (x == 0) {
			val = true;
		} else {
			val = false;
		}
		if (val == true) {
			res = true;
		} else {
			res = false;
		}
		return res;
    }

	static boolean noieLePoisson2(int a, int c){
		boolean val,
		b = (a != 0),
		d = (c != 0);
		if (b == true) {
			if (d == false) {
				val = true;
			} else {
				val = false;
			}
		} else {
			if (d == true) {
				val = true;
			} else {
				val = true; 
			}
		}
		return val;
    }
	
	static boolean noieLePoisson3(int x, int t){
		boolean val;
		if (t > 1) {
			if (t < 5) {
				if (x > 2) {
					val = true;
				} else {
					val = false;
				}
			} else {
				if (x > 2) {
					val = false;
				} else {
					val = false;
				}
			}
		} else {
			if (t < 5) {
				val = ((x > 2) && (x < 2));
			} else {
				val = false;
			}
		}
		return val;
    }
}
