package com.numbers;

import java.util.Scanner;

public class ArmStrong {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		int number = obj.nextInt();
		
		int original_number = number;
		int backup_number = number;
		int sum = 0;
		int pow = 0;
		
		while(number > 0) {
			pow++;
			number /= 10;
		}
		
		while(backup_number > 0) {
			int digit = backup_number % 10;
			sum = sum + (int)Math.pow(digit, pow);
			backup_number /=10;
		}
		
		if(sum == original_number) {
			System.out.println("Given number is a Arm Strong Number");
		}else {
			System.out.println("Given number is not a Arm strong number");
		}
	}
}
