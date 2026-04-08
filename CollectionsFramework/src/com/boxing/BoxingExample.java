package com.boxing;
public class BoxingExample {
	public static void main(String[] args) {
		
		int x = 10;
		  //Integer obj = (Integer) x; ---> Boxing
		Integer obj = x;  // Auto Boxing
		
		
		Integer obj1 = new Integer(12);
		//int y = (int) obj1; --->UnBoxing
		int y = obj1;	// Auto UnBoxing

	}

}
