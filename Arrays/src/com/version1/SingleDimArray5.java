package com.version1;

import java.util.Scanner;

public class SingleDimArray5 {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		int arr[] = new int[5];
		
		for(int index = 0; index <= arr.length-1; index++) {
			System.out.print("Enter value at index: " +index+ " ");
			arr[index] = obj.nextInt();
		}
		
		for(int index = 0; index <= arr.length-1; index++) {
			System.out.print(arr[index]+ " ");
		}
		
		System.out.println();
		
		// reverse of array :
		for(int index = arr.length-1; index >= 0; index--) {
			System.out.print(arr[index]+ " ");
		}
	}

}
