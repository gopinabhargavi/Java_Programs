package com.loops;
import java.util.Scanner;
public class DoWhileFactorial {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter a number:");
		if(obj.hasNextInt()) {
			int number = obj.nextInt();
		    if(number >= 0) {
		    	int fact = 1;
		    	int i = 1; 
				do {
					fact = fact * i;
					i++;
				}while(i <= number);
				System.out.println("factorial is: "+fact);
		    }else {
		    	System.out.println("negitive numbers are not allowed...");
		    }
		}else {
			System.out.println("Please enter integers only....");
		}
		
	}

}
