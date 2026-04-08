package com.version3;
public class Test {
	public static void main(String[] args) {
		Computer computer;
		
		computer = new Laptop();
		Developer jimin = new Developer(computer);
		jimin.startCoding();
		
		computer = new Desktop();
		Developer jk = new Developer(computer);
		jk.startCoding();
	}

}
