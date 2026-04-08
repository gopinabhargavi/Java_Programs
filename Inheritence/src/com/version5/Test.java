package com.version5;
public class Test {
	public static void main(String[] args) {

		Employee obj = new Manager(111, "Bhargavi", 90000.00);
		System.out.println(obj.getId()+" "+obj.getName()+" "+obj.getSalary());
		System.out.println(obj.bonus());
	}

}
