package com.practice;
public class AdditionMultiplication {
	public static void main(String[] args) {
		int A[][] = {{1,2,3},{4,5,6},{7,8,9}};
		int B[][] = {{9,8,7},{6,5,4},{3,2,1}};
		
		int rows = A.length;
		int cols = A[0].length;  
		
		int[][] add = new int [rows][cols];
		for(int i =0 ;i< rows;i++) {
			for(int j = 0; j<cols ;j++) {
				add[i][j] = A[i][j] +B[i][j];
				System.out.print(add[i][j]+" ");
			}
			System.out.println();
		}		
		System.out.println("Matrix Multiplication:");
		int[][] mul = new int[rows][cols];
		for(int i =0;i<rows;i++) {
			for(int j =0;j<cols;j++) {
				for(int k =0;k<cols;k++) {
					mul[i][j] += A[i][k] * B[k][j];
				}
				System.out.print(mul[i][j]+" ");
			}
			System.out.println();
		}		
	}  
}
