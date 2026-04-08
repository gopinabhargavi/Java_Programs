package com.movezerostoend;
import java.util.Arrays;
import java.util.Scanner;
public class SameArray {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("enter size of first array:");
		int n = obj.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter elements of first array:");
		for(int i =0; i<n;i++) {
			arr[i] = obj.nextInt();
		}
		
		System.out.println("enter size of second array:");
		int n1 = obj.nextInt();
		int arr1[] = new int[n1];
		System.out.println("Enter elements of second array:");
		for(int i =0; i<n1;i++) {
			arr1[i] = obj.nextInt();
		}
		//step-1:check length
		if(n!=n1) {
			System.out.println("Arrays are not equal");	
			return;
		}
		//step-2: sort both arrays.
		Arrays.sort(arr);
		Arrays.sort(arr1);
		// Step 3: Compare
		boolean isSame = true;
		for(int i =0; i<n;i++) {
			if(arr[i]!= arr1[i]) {
				isSame = false;
				break;
			}
		}
		if (isSame) {
            System.out.println("Arrays contain same elements");
        } else {
            System.out.println("Arrays do NOT contain same elements");
        }		

	}

}
