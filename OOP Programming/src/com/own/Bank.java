package com.own;
public class Bank {
	int accountNumber ;
	String name;
	double balance;
	final static double MINIMUM_BALANCE = 1000.00;
	
	public void getDetails() {
		System.out.println(" Account Number:"+accountNumber);
		System.out.println(" Name:"+name);
		System.out.println(" Balance:"+balance);
	}
	
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Deposited successfully......");
			System.out.println("updated balance is: " +balance);
		}else {
			System.out.println("invalid deposit amount");
		}
		
	}
	
	public void withDraw(double amount) {
		if(amount <= 0) {
			System.out.println("invalid withdrwal amount.");
		}else if(balance - amount >= MINIMUM_BALANCE) {
			balance -= amount;
			System.out.println("Withdraw Successed......");
			System.out.println("Remaining balance:" +balance);
		}else {
			System.out.println("Insufficent Funds....");
		}
	}
	
	public void checkBalance() {
		System.out.println("current balance:" +balance);
	}
}
