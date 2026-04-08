package com.own;

import java.util.Scanner;

	

public class PrimeNumberRange {
	public static boolean getPrime(int num) {
		if(num <=1) {
			return  false;
		}else {
			for(int i=2; i<=num/2;i++) {
				if(num%i == 0) {
					return false;
				}
			}
			return true;
		}
	}
  public static void main(String[] args) {
	Scanner obj =new Scanner(System.in);
	System.out.println("enter start num");
	int start_num = obj.nextInt();
	System.out.println("enter end num");
	int end_num = obj.nextInt();
	
	
	for(int i=start_num; i<=end_num;i++) {
		if(getPrime(i)) {
			System.out.println(i);
		}
	}
	
	
}
}
