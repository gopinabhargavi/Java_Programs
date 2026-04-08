package com.version2;
public class Employee {
	int id;
	String name;
	double salary;
	public Employee() {
		System.out.println("Object created.....");
	}
	public void getEmployeeDetails() {
		System.out.println(id+" "+name+" "+salary);
	}
}
