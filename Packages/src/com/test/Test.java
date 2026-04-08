//fully qualified name
package com.test;
public class Test {
	public static void main(String[] args) {
		com.diploma.Student obj1 = new com.diploma.Student(111, "Bashi", 575);
		
		com.btech.Student obj2 = new com.btech.Student(222, "Bablu", 545, 856);
		
		com.mtech.Student obj3 = new com.mtech.Student(333, "Anjum", 555, 963, 9.36);
		
		System.out.println(obj1);
		System.out.println(obj2);
		System.out.println(obj3);
		
		java.util.Scanner obj = new java.util.Scanner(System.in); 

	}

}
