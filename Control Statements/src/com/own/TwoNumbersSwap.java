package com.own;

import java.util.Scanner;

public class TwoNumbersSwap {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("enter the value of a:");
		int a = obj.nextInt();
		
		System.out.println("enter the value of b:");
		int b = obj.nextInt();
		
		System.out.println("The value of a is :" +a);
		System.out.println("The value of b is :" +b);
		
		a = a + b;//10+20=30=a
		b = a - b;//30-20=10=b
		a = a - b;//30-10=20=a
		
		System.out.println("The value of a after swapping is:" +a);
		System.out.println("The value of b after swapping is:" +b);
	}

}
