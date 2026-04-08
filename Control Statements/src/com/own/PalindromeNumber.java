package com.own;
import java.util.Scanner;
public class PalindromeNumber {
	public static void main(String[] args) {

		Scanner obj = new Scanner(System.in);
		System.out.println("Enter a number:");
		
		int number = obj.nextInt();
		int original_number = number;
		int rev = 0;
		
		while(number!=0) {
			int digit = number%10;
			rev = rev * 10 +digit;
			number /= 10;
		}
		System.out.println(rev);
		
		if(original_number == rev) {
			System.out.println("it is a palindrome number");
		}else {
			System.out.println("it is not a palindrome number");
		}
	}
}
