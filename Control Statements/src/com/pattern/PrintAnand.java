package com.pattern;
public class PrintAnand {
	public static void main(String[] args) {
		 
		//print A
		for(int i = 0; i <= 6; i++) {
			for(int j = 0; j <= 6; j++) {
				if(i == 3 || ((j == 0 || j == 6) && i!= 0) || (i == 0 && j != 0 && j != 6)) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		//print N
		for(int i = 0; i <= 6; i++) {
			for(int j = 0; j <= 6; j++) {
				if(j == 0 || j == 6 || i == j) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		//print D
		for(int i = 0; i <= 6; i++) {
			for(int j = 0; j <= 6; j++) {
				if(j == 0 || (j == 6 && i!= 0 && i!=6) || ((i == 0 || i ==6) && j!=6)) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}
 