package com.version4;
public class Circle {
	private double radius;
	public Circle(double radius) {
		super();
		this.radius = radius;
	}
	public void printPeriMeter() throws RadiusException {
		if(radius < 0.0) {
				throw new RadiusException("Negitive Radius not allowed...");
		}else {
			double periMeter = 2 * Math.PI * radius;
			System.out.println("Perimetre is :"+periMeter);
		}
	}
	public void printArea() throws RadiusException {
		if(radius < 0.0) {	
				throw new RadiusException("Negitive Radius not allowed...");

		}else {
			double area =  Math.PI * Math.pow(radius, 2);
			System.out.println("Area is :"+area);
		}
		
	}
	
}
