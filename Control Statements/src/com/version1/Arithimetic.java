package com.version1;
import java.util.Scanner; 
public class Arithimetic {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("Select Operation:");
		System.out.println("1. + Addition");
		System.out.println("2. - Subtraction");
		System.out.println("3. * Multiplication ");
		System.out.println("4. / Division");
		System.out.println("5. % Modulus");
		
		int operation = obj.nextInt();
		
		System.out.println("Enter a value:");
		double a = obj.nextDouble();
		
		System.out.println("Enter b value:");
		double b = obj.nextDouble();
		
		if(operation == 1) {
			double result = a + b;
			System.out.println("Addition is:" +result);
		}else {
			if(operation == 2) {
				double result = a - b;
				System.out.println("Subtraction is:" +result);
			}else {
				if(operation == 3) {
					double result = a * b;
					System.out.println("Multiplication is:" +result);
				}else {
					if(operation == 4) {
						double result = a / b;
						System.out.println("Division is:" +result);
					}else {
						if(operation == 5) {
							double result = a % b;
							System.out.println("Modulus is:" +result);
						}else {
							System.out.println("Please enter valid operation");
						}
					}
				}
			}
		}

	}

}
