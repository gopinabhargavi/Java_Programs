package com.version3;
public class Circle {
	private double radius;
	public Circle(double radius) {
		super();
		this.radius = radius;
	}
	public void printPeriMeter() {
		if(radius < 0.0) {
			try {
				throw new RadiusException("Negitive Radius not allowed...");
			}
			catch(RadiusException e) {
				System.out.println("Hello Bhagyam dont enter negitive radius....");
			}
		}else {
			double periMeter = 2 * Math.PI * radius;
			System.out.println("Perimetre is :"+periMeter);
		}
	}
	public void printArea() {
		if(radius < 0.0) {
			try {
				throw new RadiusException("Negitive Radius not allowed...");
			}
			catch(RadiusException e) {
				System.out.println("Hello Bhagyam dont enter negitive radius....");
			}
		}else {
			double area =  Math.PI * Math.pow(radius, 2);
			System.out.println("Area is :"+area);
		}
		
	}
	
}
