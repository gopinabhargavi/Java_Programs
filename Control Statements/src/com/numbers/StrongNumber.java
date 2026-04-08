package com.numbers;
import java.util.Scanner;
public class StrongNumber {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		int number = obj.nextInt();
		
		int original_number = number;
		int sum = 0;
		
		while(number > 0) {
			int digit = number % 10;
			sum = sum +Factorial.getFactorial(digit);
			number /= 10;
		}
		
		if(sum == original_number) {
			System.out.println("Given number is a strong number");
		}else {
			System.out.println("Given number is not  a strong number");
		}	

	}

}
