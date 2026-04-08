package com.version3;
public class Test {
	public static void main(String[] args) {
	Circle obj1 = new Circle(1.45);
	obj1.printArea();
	obj1.printPeriMeter();
	
	System.out.println("============");
	
	Circle obj2 = new Circle(-3.45);
	obj2.printArea();
	obj2.printPeriMeter();

	}

}
