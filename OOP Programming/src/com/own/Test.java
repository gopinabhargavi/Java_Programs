package com.own;
import java.util.Scanner;
public class Test {
	public static void main(String[] args) {
		Bank obj1 = new Bank();
		
		obj1.accountNumber = 1235689;
		obj1.name = "Bhargavi";
		obj1.balance = 50000.00;
		
		Scanner obj = new Scanner(System.in);
		System.out.println("enter operation:");
		System.out.println("1. balance");
		System.out.println("2. deposit");
		System.out.println("3.withdraw");
		int operation = obj.nextInt();
		
		switch(operation) {
		
		case 1:
			System.out.println("enter amount to deposit:");
			double deposit = obj.nextDouble();
			obj1.deposit(deposit);
			break;
		case 2:
			System.out.println("enter amount to withdraw:");
			double withDraw = obj.nextDouble();
			obj1.withDraw(withDraw);
			break;
		case 3:
			obj1.checkBalance();
		default:
			System.out.println("enter valid operation");
			
		}

	}

}
