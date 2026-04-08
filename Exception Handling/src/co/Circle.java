package co;
public class Circle {
	double radius;
	public void getPeriMeter() throws RadiusException {
		if(radius < 0.0){
			throw new RadiusException("-ve values of radius is not allowed");
		}else {
			double periMeter =2*Math.PI*radius;
			System.out.println("peri meter is: "+periMeter);
		}
		
	}
	
	public void getArea() throws RadiusException {
		if(radius < 0.0) {
				throw new RadiusException("-ve radius is not allowed...");
		}else {
			double area = Math.PI * Math.pow(radius, 2);
			System.out.println("Area is: "+area);
		}
		
	}
}
