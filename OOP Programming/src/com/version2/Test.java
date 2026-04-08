package com.version2;
public class Test {
	public static void main(String[] args) {
		Student obj1 = new Student();
		
		Student obj2 = new Student();
		
		obj1.id = 111;
		obj1.name = "Bhargavi";
		obj1.cgpa = 8.0;
		obj1.college = "ABCD College";
		
		obj2.id = 112;
		obj2.name = "Saradha";
		obj2.cgpa = 9.0;
		obj2.college = "ABCD College";
		
		obj1.getDetails();
		obj2.getDetails();
		

	}

}
