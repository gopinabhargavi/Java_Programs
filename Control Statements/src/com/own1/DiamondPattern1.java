package com.own1;
import java.util.Scanner;
public class DiamondPattern1 {
	public static void getPattern(int lines) {
		for(int line =1; line <=lines; line++) {
			for(int space = 1; space <=lines-line;space++) {
				System.out.print(" ");
			}
			for(int star = 1; star <= (2 * line-1); star++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		
		for(int line = lines-1; line >= 1;line--) {
			for(int space = 1; space <= lines-line; space++) {
				System.out.print(" ");
			}
			for(int star = 1; star <=(2 *line-1); star++) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("enter a lines");
		int lines=obj.nextInt();
		getPattern(lines);
		

	}

}
