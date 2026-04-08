package com.methods2;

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
		
		char operation = obj.next().charAt(0); 
		
		System.out.println("Enter a value:");
		double a = obj.nextDouble();
		
		System.out.println("Enter b value:");
		double b = obj.nextDouble();
		
		switch(operation) {
		case '+':
			System.out.println("Addition is:" +Arithmetic.add(a, b));
			break;
		case '-':
			System.out.println("Subtraction is:" +Arithmetic.sub(a, b));
			break;
		case '*':
			System.out.println("Multiplication is:" +Arithmetic.mul(a, b));
			break;
		case '/':
			System.out.println("Division is:" +Arithmetic.div(a, b));
			break;
		case '%':
			System.out.println("Modulus is:" +Arithmetic.mod(a, b));
			break;
		default:
			System.out.println("Please enter valid operation");
		}
	}

}
