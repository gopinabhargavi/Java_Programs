package com.practice1;

import java.util.Scanner;

public class SecondMinMax {
	public static void printMinMax(int input[]) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		int secmin = Integer.MAX_VALUE;
		int secmax = Integer.MIN_VALUE;
		
		for(int x : input) {
			if(x < min) {
				secmin = min;
				min = x;
			}else if(x > min && x < secmin) {
				secmin = x;
			}
			if(x > max) {
				secmax = max;
				max = x;
			}else if(x < max && x > secmax) {
				secmax = x;
			}
		}
		System.out.println("Minimum value "+min);
		System.out.println("Maximum value "+max);
		System.out.println("Second Minimum value "+secmin);
		System.out.println("Second Maximum value "+secmax);
	}
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		int arr[] = {-2266, 4578, -2374, 9946, -74312, -21, 8426};
		
//		for (int i = 0; i < arr.length; i++) {
//			System.out.println("Enter value at position "+i);
//			arr[i] = obj.nextInt();
//		}
		printMinMax(arr);
		obj.close();

	}

}
