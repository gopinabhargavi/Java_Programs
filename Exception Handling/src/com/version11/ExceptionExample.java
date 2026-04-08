package com.version11;
import java.util.InputMismatchException;
import java.util.Scanner;
public class ExceptionExample {
	public static void main(String[] args) {
		
		try (Scanner obj = new Scanner(System.in);){ //try with resource...
			System.out.println("Enter a: ");
			int a = obj.nextInt();
			
			System.out.println("Enter b: ");
			int b = obj.nextInt();
			
			int c = a/b;
			System.out.println("Division is: "+c);
			
			
		}catch(ArithmeticException e) {
			System.out.println("Hello Bhagyam dont enter b value as zero....");
		}
		catch(InputMismatchException e){
			System.out.println("Hello Bhagyam please enter integers only...");
		}
		
	}
}
