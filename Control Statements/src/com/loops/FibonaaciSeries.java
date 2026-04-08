package com.loops;

import java.util.Scanner;

public class FibonaaciSeries {

	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		
		System.out.println("Enter range:");
		int range = obj.nextInt();
		
		int first = 0; // 1st number in the series
		int second = 1; // 2nd number in the series
		
		System.out.print(first +" "+ second +" ");
		
		for(int i = 3; i <= range; i++) {  // (i=3)is a 3rd number in the series
			int next = first + second;
			System.out.print(next+ " ");
			first = second;
			second = next;
		}

	}

}
