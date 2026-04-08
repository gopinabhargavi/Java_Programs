package com.own1;

import java.util.Scanner;

public class NumberPattern1 {
	public static void printPattern(int lines) {
		for(int line=1;line<=lines;line++) {
			for(int star=1;star<=line;star++) {
				System.out.print(star+ " ");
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