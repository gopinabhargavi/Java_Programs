package com.version4;
public class Employee {
	int id;
	String name;
	double salary;
	public Employee() {
		System.out.println("Object created.....");
	}
	
	public Employee(int id, String name, double salary){
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public void getEmployeeDetails() {
		System.out.println(id+" "+name+" "+salary);
	}
}
