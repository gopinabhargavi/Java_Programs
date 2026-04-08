package com.movezerostoend;
import java.util.Arrays;
import java.util.Scanner;
public class MoveZero {
   public static void main(String[] args) {
	   Scanner obj = new Scanner(System.in);
	   System.out.println("enter no.of elements:");
	   int n = obj.nextInt();
	   int arr[] = new int[n];
	   
	   System.out.println("enter elements:");
	   for(int i =0; i< n;i++) {
		   arr[i] = obj.nextInt();
	   }
	   int index =0;
	   //move non-zero elements forward
	   for(int i =0 ; i<n; i++) {
		   if(arr[i]!=0) {
			   arr[index] = arr[i];
			   index++;
		   }
	   }
	   //fill remaning positions with 0
	   while(index <n) {
		   arr[index] = 0;
		   index ++;
	   }
	   
	   System.out.println("Array after moving zeros:");
//	   System.out.println(Arrays.toString(arr));
	   for(int x : arr) {
		   System.out.print(x +" ");
	   }
	   
   }
}
