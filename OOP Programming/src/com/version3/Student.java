package com.version3;
public class Student {
	int id; //instance variable
	String name; //instance variable
	double cgpa; //instance variable
	static String college; //static variable-->all objects effect
	
	public void getDetails() {
		System.out.println(id+" "+name+" "+cgpa+" "+college);
	}
}
