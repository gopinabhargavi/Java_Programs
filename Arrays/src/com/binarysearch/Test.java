package com.binarysearch;
import java.util.Scanner;
public class Test {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("enter no.of elements:");
		int n =obj.nextInt();
		
		int arr[] = new int [n];
		
		System.out.println("enter elements in sorted order:");
		for(int i =0; i<n;i++) {
			arr[i] = obj.nextInt();
		}
		
		System.out.println("Enter Element to search:");
		int target = obj.nextInt();
		
		int result = BinarySearch.search(arr,target);
		
		 if(result != -1) {
	            System.out.println("Element found at index: " + result);
	        }
	        else {
	            System.out.println("Element not found");
	        }
	}

}
