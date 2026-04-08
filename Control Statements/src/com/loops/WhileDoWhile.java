package com.loops;

public class WhileDoWhile {

	public static void main(String[] args) {
		
		int x = 0;
		
		int y =  0;
		
		while(x > 0) {
			System.out.println("In while loop....");
			System.out.println(x);
			x--;
		}
		
		do {
			System.out.println("In Do while loop....");
			System.out.println(y);
			y--;
		}while(y > 0);

	}

}
