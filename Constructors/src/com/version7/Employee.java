package com.version7;
public class Employee {
	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary){
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public Employee(Employee obj1) {
		 this.id = obj1.id;
		 this.name = obj1.name;
		 this.salary = obj1.salary;
	}
	public void getEmployeeDetails() {
		System.out.println(id+" "+name+" "+salary);
	}
}
