package com.version3;
public class Test {
	public static void main(String[] args) {
		Student obj1 = new Student();
		
		Student obj2 = new Student();
		
		Student.college = "ABCD College"; // static variable called by class.
		
		obj1.id = 111;
		obj1.name = "Bhargavi";
		obj1.cgpa = 8.0;
		
		
		obj2.id = 112;
		obj2.name = "Saradha";
		obj2.cgpa = 9.0;
		
		
		obj1.getDetails();
		obj2.getDetails();
		

	}

}
