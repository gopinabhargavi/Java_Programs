package com.version1;
public class Test {
	public static void main(String[] args) {

		Manager obj = new Manager();
		
		obj.setId(111);
		obj.setName("Bhargavi");
		obj.setSalary(90000.00);
		
		System.out.println(obj.getId()+" "+obj.getName()+" "+obj.getSalary());
	}

}
