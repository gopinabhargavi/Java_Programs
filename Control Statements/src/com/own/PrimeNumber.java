package com.own;
import java.util.Scanner;
public class PrimeNumber {
	public static void main(String[] args) {
//prime number-a number divisible by 1 and itself. 2,3,5,7,11,13,17,
		Scanner obj = new Scanner(System.in);
		
		System.out.println("enter a number:");
		int number = obj.nextInt();
		 boolean isPrime = true;
		 
		 if(number <= 1) {
			 isPrime = false;
		 }else {
			 for(int i = 2; i <= number/2; i++) {
				 if(number%i == 0) {
					 isPrime = false;
					 break;
				 }
			 }
		 }
		 
		 if(isPrime) {
			 System.out.println(number + " is a prime number. ");
		 }else {
			 System.out.println(number + "is not a prime");
		 }
	}
}
