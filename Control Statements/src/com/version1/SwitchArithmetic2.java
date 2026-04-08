package com.version1;

import java.util.Scanner;

public class SwitchArithmetic2 {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("Select Operation:");
		System.out.println(" + Addition");
		System.out.println(" - Subtraction");
		System.out.println(" * Multiplication ");
		System.out.println(" / Division");
		System.out.println(" % Modulus");
		
		char operation = obj.next().charAt(0); // charAt(0) = index position '+'
		
		System.out.println("Enter a value:");
		double a = obj.nextDouble();
		
		System.out.println("Enter b value:");
		double b = obj.nextDouble();
		
		switch(operation) {
		case '+':
			double result = a + b;
			System.out.println("Addition is:" +result);
			break;
		case '-':
			result = a - b;
			System.out.println("Subtraction is:" +result);
			break;
		case '*':
			result = a * b;
			System.out.println("Multiplication is:" +result);
			break;
		case '/':
			result = a / b;
			System.out.println("Division is:" +result);
			break;
		case '%':
			result = a % b;
			System.out.println("Modulus is:" +result);
			break;
		default:
			System.out.println("Please enter valid operation");
		}
	}

}
