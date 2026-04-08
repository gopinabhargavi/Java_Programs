package com.version1;
import java.util.Scanner;
public class ExceptionExample {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter a: ");
		int a = obj.nextInt();
		
		System.out.println("Enter b: ");
		int b = obj.nextInt();
		
		try {
			int c = a/b;
			System.out.println("Division is: "+c);
		}catch(ArithmeticException e) {
			System.out.println("Hello Bhagyam dont enter b value as zero....");
		}
	}
}
