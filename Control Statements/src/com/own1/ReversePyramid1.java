package com.own1;

import java.util.Scanner;

public class ReversePyramid1 {
	
		public static void printPattern(int lines) {
			for(int line=lines;line>=1;line--) {
				for(int space=1;space<=lines-line;space++) {
					System.out.print(" ");
				}
				for(int star=1;star<=(2*line-1);star++) {
					System.out.print("*");
				}
				System.out.println();
			}
		}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of lines in the pattern:");
		int lines=sc.nextInt();
		printPattern(lines);
	}
}
