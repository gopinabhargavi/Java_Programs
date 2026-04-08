package com.version7;
public class Test {
	public static void main(String[] args) {
	
	Circle obj2 = new Circle(-3.45);
	try {
		obj2.printArea();
		obj2.printPeriMeter();
	}
	catch(RadiusException e) {
		System.err.println(e.getMessage());
	}
	

	}

}
