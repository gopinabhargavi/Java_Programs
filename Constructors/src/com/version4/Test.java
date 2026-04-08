package com.version4;
public class Test {
	public static void main(String[] args) {
		Employee obj1 = new Employee();
		obj1.getEmployeeDetails();
		
		Employee obj2 = new Employee(72, "Bhargavi" , 90000.00);
		obj2.getEmployeeDetails();
		
		Employee obj3 = new Employee(82, "Saradha" , 85000.00);
		obj3.getEmployeeDetails();

	}

}
