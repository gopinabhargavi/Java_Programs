package com.loops;

import java.util.Scanner;

public class WhileLoopExample {

	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter Your name to get wishes...");
			System.out.println("Enter EXIT to exit from the program");
			
			String name = obj.nextLine();
			if(name.equalsIgnoreCase("EXIT")) {
				break;
			}else {
				System.out.println("Hello " +name+ " Good Morning!");
			}
		}

	}

}
