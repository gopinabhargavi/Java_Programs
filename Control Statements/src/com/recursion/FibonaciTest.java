package com.recursion;

public class FibonaciTest {

	public static void main(String[] args) {
//		 int result = Fibonacci.getFibonacci(4);
//	        System.out.println(result);
//
//	        result = Fibonacci.getFibonacci(9);
//	        System.out.println(result);
	        
	        int range = 10;

	        for (int i = 0; i < range; i++) {
	            System.out.print(Fibonacci.getFibonacci(i) + " ");
	        }

	}

}
