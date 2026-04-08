package com.version2;
public class Test {
	public static void main(String[] args) {
//		Laptop laptop = new Laptop();
//		Developer jimin = new Developer(laptop);
//		jimin.startCoding();
		
//	------tightly coupled-----------
		
		Desktop desktop = new Desktop();
		Developer jk = new Developer(desktop);
		jk.startCoding();
	}

}
