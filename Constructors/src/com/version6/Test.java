package com.version6;
public class Test {
	public static void main(String[] args) {
	 Employee obj1 = new Employee(11,"Teddy", 74000.00);
	 
	 Employee obj2 = obj1; //Shallow copy--if we made any changes another object will also effect.
	 
	 obj2.id = 12;
	 
	 obj2.getEmployeeDetails();
	 
	 obj1.getEmployeeDetails();

	}

}
