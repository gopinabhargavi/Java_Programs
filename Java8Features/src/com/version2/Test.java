package com.version2;
public class Test {
	public static void main(String[] args) {
	int result = 0;
	
	result = DoArithmetic.doOperation(10, 20, (a, b) -> {return a + b;});
	System.out.println(result);
	
	result = DoArithmetic.doOperation(10, 20, (a, b) -> {return a * a + b * b;});
	System.out.println(result);

	}

}
