package com.version6;
public class Test {
	public static void main(String[] args) {
		
//		Employee obj = (Employee)new Manager(111, "Bhargavi", 90000.00);
		
		Employee obj = new Manager(111, "Bhargavi", 90000.00);//upcasting
		System.out.println(obj.getId()+" "+obj.getName()+" "+obj.getSalary());
		System.out.println(obj.bonus());
		
		((Manager)obj).setDop("12/02/2022"); //down casting
		System.out.println(((Manager)obj).getDop()); //down casting
	}

}
