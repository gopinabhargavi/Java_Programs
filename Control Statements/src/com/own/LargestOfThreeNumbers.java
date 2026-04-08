package com.own;

import java.util.Scanner;

public class LargestOfThreeNumbers {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("enter first number:");
		int num1 = obj.nextInt();
		
		System.out.println("enter second number:");
		int num2 = obj.nextInt();
		
		System.out.println("enter third number:");
		int num3 = obj.nextInt();
		
		if(num1 > num2) {
			if(num1 > num3) {
				System.out.println(num1 + " is the largest number.");
			}else {
				System.out.println(num3 + "is the largest number.");
			}
		}else {
			if(num2 > num3) {
				System.out.println(num2 + " is the largest number.");
			
			}else {
				System.out.println(num3 + " is the largest number");
			}
		}
	}

}
