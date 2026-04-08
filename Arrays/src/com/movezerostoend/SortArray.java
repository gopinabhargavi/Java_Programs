package com.movezerostoend;
import java.util.Arrays;
import java.util.Scanner;
public class SortArray {
	public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = obj.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = obj.nextInt();
        }

       for(int i=0;i<n-1;i++) {
    	   for(int j=0;j<n-1-i;j++) {
    		   if(arr[j] > arr[j+1]) {
    			   int temp = arr[j];
    			   arr[j] = arr[j+1];
    			   arr[j+1] = temp;
    		   }
    	   }
       }
       for(int i=0;i<n;i++) {
    	   System.out.println(arr[i]+" ");
       }

        
	}

}
