package com.practice;
public class MinMax {
	public static void printMax(int arr[]) {
		int min = arr[0];
		int max = arr[1];
		
		for(int x : arr) {
			if(x < min) {
				min = x;
			}
			if(x > max) {
				max = x;
			}
		}
		System.out.println("Minimum value is:" +min);
		System.out.println("Maximumu value is:" +max);
	}
	
	public static void main(String[] args) {
		int arr[] = {-111, 142, 14, 85,  -96, 25};
		printMax(arr);
	}

}
