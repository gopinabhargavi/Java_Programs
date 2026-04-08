package com.own1;
import java.util.Scanner;
public class Test {
	public static void main(String[] args) {
		Scanner obj=new Scanner(System.in);
		System.out.println("enter the size of the array");
		int n=obj.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("enter the value in array at: "+i);
			a[i]=obj.nextInt();
		}
		MoveZeroes m=new MoveZeroes();
		 m.Move(a);
		
	}
}
