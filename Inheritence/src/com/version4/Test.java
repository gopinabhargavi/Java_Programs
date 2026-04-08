package com.version4;
public class Test {
	public static void main(String[] args) {

		Manager obj = new Manager(111, "Bhargavi", 90000.00);
		System.out.println(obj.getId()+" "+obj.getName()+" "+obj.getSalary());
		System.out.println(obj.bonus());
	}

}
