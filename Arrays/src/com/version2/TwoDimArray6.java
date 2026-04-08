package com.version2;

import java.util.Scanner;

public class TwoDimArray6 {
	public static void main(String[] args) {
		
		int arr[][] =new int[3][3] ;
		Scanner obj = new Scanner(System.in);
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
			 	System.out.print("Enter value at position :" +i+" "+j+" ");
			 	arr[i][j] = obj.nextInt();
			}
		}
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
			 	System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
