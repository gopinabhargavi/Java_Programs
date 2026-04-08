package com.version1;

public class TypeCasting {

	public static void main(String[] args) {
		
		//implicit type conversion
		int a = 10; // 4 bytes -- Source
		
        //double b = (double)a; -- no need -- automatically will done  by compiler
		double b = a; // 8 bytes -- Destination
		
		System.out.println(b);
		
		//explicit type conversion
		double c = 8.9685698469; // 8 bytes -- Source
		
		short d = (short)c; // 2 bytes -- Destination
		
		System.out.println(d);  // data loss -- o/p =8

	}

}
