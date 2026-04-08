package com.own1;

import java.util.Scanner;

public class TestSort {
	public static void main(String[] args) {
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter size:");
        int n = obj.nextInt();

        int arr[] = new int[n];
       
        for(int i = 0; i < n; i++) {
        	 System.out.println("enter the value in array at: "+i);
            arr[i] = obj.nextInt();
        }
        
        Sort s=new Sort();
        s.Array(arr);

        System.out.println("Sorted array:");
        for(int x : arr) {
            System.out.print(x + " ");
        }
	}
}
