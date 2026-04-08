package com.own1;

import java.util.Scanner;

public class HallowNumberDiamond {
	  public static void printPattern(int lines) {

	        for (int line = 1; line <= lines; line++) {
	            for (int space = 1; space <= lines - line; space++) {
	                System.out.print("  ");
	            }

	            for (int num = 1; num <= line; num++) {
	                if (num == 1 || num == line || line == 1) {
	                    System.out.print(num + " ");
	                } else {
	                    System.out.print("  ");
	                }
	            }
	            System.out.println();
	        }

	        for (int line = lines - 1; line >= 1; line--) {
	            for (int space = 1; space <= lines - line; space++) {
	                System.out.print("  ");
	            }

	            for (int num = 1; num <= line; num++) {
	                if (num == 1 || num == line || line == 1) {
	                    System.out.print(num + " ");
	                } else {
	                    System.out.print("  ");
	                }
	            }
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter number of lines in the pattern:");
	        int lines = sc.nextInt();
	        printPattern(lines);
	    }
}
