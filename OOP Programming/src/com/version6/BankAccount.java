package com.version6;
public class BankAccount {
	String accountNumber;
	String name;
	double balance;
	static final double MINIMUM_BALANCE = 1000.00;
	public void getDetails() {
		System.out.println("Account Number "+accountNumber);	
		System.out.println("Customer Name " +name);
		System.out.println("Balance "+balance);
	}
	
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Amount deposited successfully.......");
	}
	
	public void withDraw(double amount) {
		if(balance - amount >= MINIMUM_BALANCE) {
			balance = balance - amount;
			System.out.println("Amount withDraw Successfully.....");
		}else {
			System.out.println("Insufficient Funds.....");
		}
	}		
}
