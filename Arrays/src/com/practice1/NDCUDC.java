package com.practice1;
import java.util.Scanner;
public class NDCUDC {
	public static void printNDCUDC(int number) {
		int digit[] = new int[10];
		int ndc = 0;
		int udc = 0;
		while(number > 0) {
			int i = number % 10;
			digit[i]++;
			number = number / 10;
		}
		for (int i = 0; i < digit.length; i++) {
			if(digit[i] >= 1) {
				udc++;
			}
			if(digit[i] == 1) {
				ndc++;
			}
		}
		System.out.println("Unique digits count "+udc);
		System.out.println("Non repeated digits count "+ndc);
	}
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = obj.nextInt();
		printNDCUDC(number);

	}

}
