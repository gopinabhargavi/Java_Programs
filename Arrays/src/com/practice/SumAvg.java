package com.practice;

import java.util.Scanner;

public class SumAvg {
	public static void printSumAvg(double marks[]){
		double minMarks = marks[0];
		double maxMarks = marks[0];
		double sum = 0;
		
		for(double x : marks) {
			if(x < minMarks) {
				minMarks = x;
			}
			if(x > maxMarks) {
				maxMarks = x;
			}
			sum += x;
		}
		
		double avg = sum / marks.length;
		
		System.out.println("Min Marks:" +minMarks);
		System.out.println("Max Marks:" +maxMarks);
		System.out.println("Total Marks:" +sum);
		System.out.println("Average Marks:" +avg);
	}
	
	public static void main(String[] args) {
		double marks[] = new double[6];
		Scanner obj = new Scanner(System.in);
		
		for (int i = 0; i < marks.length; i++) {
			System.out.println("Enter subject:" +(i+1)+ " " +"Marks");
			marks[i] = obj.nextInt();
		}
		printSumAvg(marks);
		

	}

}
