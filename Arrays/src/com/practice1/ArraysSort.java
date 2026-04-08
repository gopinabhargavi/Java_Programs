package com.practice1;
public class ArraysSort {
	public static void sort(int input[]) {
		for (int i = 0; i < input.length; i++) {
			for (int j = i+1; j < input.length; j++) {
				if(input[i] > input[j]) {
					int temp = input[i];
					input[i] = input[j];
					input[j] = temp;
				}
			}
		}
	}
	public static void main(String[] args) {
		int arr[] = {72, 45, -63, 147, -420, 96, 17};
		sort(arr);
		System.out.println("After sorting ");
		for(int x : arr) {
			System.out.println(x);
		}
	}

}
