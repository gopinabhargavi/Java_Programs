package co;
public class Test {
	public static void main(String[] args) {
		Circle obj = new Circle();
		obj.radius = -2;
		try {
		obj.getArea();
		obj.getPeriMeter();
		}catch(RadiusException e) {
			System.out.println("please enter correct values...");
		}
		

	}

}
