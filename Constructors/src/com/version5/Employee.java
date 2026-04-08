package com.version5;
public class Employee {
	int id;
	String name;
	double salary;
	public Employee() {
		System.out.println("Object created.....");
	}
	
	public Employee(int id, String name, double salary){
		this();
		System.out.println("3 Parameter constructor");
	}
	
	public Employee(int id, String name){
		this(572, "Bhargav", 60000.00);
		System.out.println("2 Parameter constructor");
	}
	
}
