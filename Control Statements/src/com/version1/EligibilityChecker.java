package com.version1;
import java.util.Scanner;
public class EligibilityChecker {
	public static void main(String[] args) {
	Scanner obj = new Scanner(System.in);
	
	System.out.println("Enter your Name:");
	String name =obj.nextLine(); // to take full name

	System.out.println("Enter your Age:");
	if(obj.hasNextInt()) {  //to check the value is in integer or not 
		int age = obj.nextInt(); // variable
		
		if(age >= 0 && age <= 100) {  
			if(age >= 18) {
				System.out.println("Hello " +name+ " You are eligible for vote");
			}else {
				System.out.println("Hello " +name+ " You are note eligible for vote");
			}	
		}else {
			System.out.println("Hello " +name+ " please enter age between 0 to 100");
		}	
	}else {
		System.out.println("Hello " +name+ " please check your input... ");
	}
	}

}
