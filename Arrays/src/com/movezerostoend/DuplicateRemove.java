package com.movezerostoend;

import java.util.Scanner;

public class DuplicateRemove {

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("enter no.of elements:");
		int n = obj.nextInt();
		
		int arr[] = new int[n];
		
		System.out.println("enter elements:");
		for(int i=0 ;i<n;i++) {
			arr[i] = obj.nextInt();
		}
		
		System.out.println("Array After removing duplicates: ");
		
		for(int i =0; i<n;i++) {
			boolean isDuplicate = false;
			
			for(int j=0; j<i;j++) {
				if(arr[i] == arr[j]) {
					isDuplicate = true;
					break;
				}
			}
			
			if(!isDuplicate) {
				System.out.println(arr[i]+" ");
			}
		}
		obj.close();
	}

}
