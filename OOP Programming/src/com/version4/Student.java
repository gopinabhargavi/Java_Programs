package com.version4;
public class Student {
	int id; //instance variable
	String name; //instance variable
	double cgpa; //instance variable
	final static String college = "ABCD College"; //static variable-->all objects effect
	
	public void getDetails() {
		System.out.println(id+" "+name+" "+cgpa+" "+college);
	}
}
