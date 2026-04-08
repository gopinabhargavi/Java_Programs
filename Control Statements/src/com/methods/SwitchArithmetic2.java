package com.methods;

import java.util.Scanner;

public class SwitchArithmetic2 {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		Arithmetic obj2 = new Arithmetic();
		
		System.out.println("Select Operation:");
		System.out.println(" + Addition");
		System.out.println(" - Subtraction");
		System.out.println(" * Multiplication ");
		System.out.println(" / Division");
		System.out.println(" % Modulus");
		
		char operation = obj.next().charAt(0); 
		
		System.out.println("Enter a value:");
		double a = obj.nextDouble();
		
		System.out.println("Enter b value:");
		double b = obj.nextDouble();
		
		switch(operation) {
		case '+':
			System.out.println("Addition is:" +obj2.add(a, b));
			break;
		case '-':
			System.out.println("Subtraction is:" +obj2.sub(a, b));
			break;
		case '*':
			System.out.println("Multiplication is:" +obj2.mul(a, b));
			break;
		case '/':
			System.out.println("Division is:" +obj2.div(a, b));
			break;
		case '%':
			System.out.println("Modulus is:" +obj2.mod(a, b));
			break;
		default:
			System.out.println("Please enter valid operation");
		}
	}

}
