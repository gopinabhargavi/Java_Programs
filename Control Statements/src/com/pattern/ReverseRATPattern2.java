//reverse right angle pattern 
package com.pattern;
import java.util.Scanner;
public class ReverseRATPattern2 { 		
	public static void printPattern(int lines) {
		for(int line = lines; line >= 1; line--) {
			for(int star = 1; star <= (2 * line -1); star++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter number of lines in the pattern");
		int lines = obj.nextInt();
		printPattern(lines);

	}

}
