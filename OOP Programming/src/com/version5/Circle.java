package com.version5;
public class Circle {
	double radius;
	public void printArea() {
		double area = Math.PI * Math.pow(radius, 2); //local variables--cant have default values
		System.out.println("Area of circle is "+area);
	}
	public void printPeriMeter() {
		double periMeter = 2 * Math.PI * radius; //local variable--can access only within the block
		System.out.println("Perimeter of circle is "+periMeter);
	}
}
