//6-->1+2+3=6			28-->1+2+4+7+14=28---->last number{14+14=28}--num/2
package com.own;
import java.util.Scanner;
public class PerfectNumber {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("enter a number");
		int number = obj.nextInt();
		
		int sum = 0;
		for(int i=1;i<=number/2;i++) {
			if(number%i == 0) {
				sum+= i;
			}
		}
		if(sum== number) {
			System.out.println("pefrect");
		}else {
			System.out.println("no");
		}

	}

}
