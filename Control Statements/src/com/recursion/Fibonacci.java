package com.recursion;

public class Fibonacci {
	  public static int getFibonacci(int number) {
	        if (number == 0) {
	            return 0;
	        } else if (number == 1) {
	            return 1;
	        } else {
	            return getFibonacci(number - 1) + getFibonacci(number - 2);
	        }
	    }

}
