package com.practice;
public class SecondMinMax {
	public static void getSecondMinMax(int arr[]) {
		int min = arr[0];
		int max = arr[0];
		
		for(int x : arr) {
			if( x< min) {
				min =x;
			}
			if(x > max) {
				max = x;
			}
		}
		
		int secondMin = Integer.MAX_VALUE;
		int secondMax = Integer.MIN_VALUE;
		
		for(int x : arr) {
			if( x > min && x <secondMin) {
				secondMin = x;
			}
			if( x <max && x >secondMax) {
				secondMax = x;
			}
		}
		
		System.out.println("Minimum values is:" + min);
		System.out.println("Maximum values is:" + max);
		System.out.println("Second Minimum values is:" + secondMin);
		System.out.println("Second Maximum values is:" + secondMax);
	}
	public static void main(String[] args) {
		int arr[] = {-45,15,120,79,85,72};
		getSecondMinMax(arr);
		

	}

}
