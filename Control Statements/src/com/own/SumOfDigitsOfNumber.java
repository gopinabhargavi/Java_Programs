package com.own;
import java.util.Scanner;
public class SumOfDigitsOfNumber {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("enter a number:");
		int num = obj.nextInt();
		int sum = 0;
		
		while(num > 0) {
			int digit = num % 10;
			sum = sum + digit;
			num/= 10;
		}
		System.out.println("The sum is: " +sum);
	}

}
