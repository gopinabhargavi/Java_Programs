package com.version7;
public class Test {
	public static void main(String[] args) {
	 Employee obj1 = new Employee(11,"Teddy", 74000.00);
	 
	 Employee obj2 = new Employee(obj1); //Deep copy
	 
	 obj2.id = 12;
	 
	 obj2.getEmployeeDetails();
	 
	 obj1.getEmployeeDetails();

	}

}
