package com.version8;
import java.util.Scanner;
public class VoteChecker {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter your age: ");
		
		if(obj.hasNextInt()) {
			int age = obj.nextInt();
			if(age < 0) {
				try {
					throw new ArithmeticException("Negitive age is not allowed...");
				}catch(ArithmeticException e) {
					System.out.println(e.getMessage());
				}
			}else {
				if(age >= 18) {
					System.out.println("You are eligible to vote..");
				}else {
					System.out.println("You are not eligible to vote..");
				}
			}
		}else {
			System.out.println("Please enter integers only..");
		}
		
	}

}
