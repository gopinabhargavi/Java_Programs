package com.numbers;
public class Factorial {
	public static int getFactorial(int number) {
		int fact = 1;
		for(int i = 1; i <= number; i++) {
			fact = fact * i;
		}
		return fact;
	}
}
