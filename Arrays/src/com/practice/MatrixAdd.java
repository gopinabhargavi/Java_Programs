package com.practice;

import java.util.Scanner;

public class MatrixAdd {

	public static void main(String[] args) {
		
		int a[][] = new int[3][3];
		int b[][] = new int[3][3];
		int sum[][] = new int[3][3];
		
		Scanner obj = new Scanner(System.in);
		System.out.println("enter first matrix:");
		for(int i = 0; i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				a[i][j]=obj.nextInt();
			}
		}
		
		System.out.println("enter second matrix:");
		for(int i=0;i<b.length;i++) {
			for(int j=0;j<=b[i].length;j++) {
				b[i][j]=obj.nextInt();
			}
		}
		
		System.out.println("Matrix Addition:");
		for(int i=0;i<=sum.length-1;i++) {
			for(int j=0;j<=sum[i].length-1;j++) {
				sum[i][j] = a[i][j] + b[i][j];
				System.out.print(sum[i][j]+ " ");
			}
			System.out.println();
			
		}

	}

}
