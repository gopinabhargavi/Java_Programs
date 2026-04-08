package com.version8;
import java.util.Scanner;
public class ForFactorial {
public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int number = obj.nextInt();
			
	    assert number >= 0 : "Negative numbers are not allowed";
	    
	    int fact = 1;
	    for (int i = 1; i <= number; i++) {
	    	fact = fact * i;
		}

		// Assert result is valid
		assert fact >= 1 : "Factorial must be >= 1";
		System.out.println("Factorial is: " + fact);
		
	}

}
