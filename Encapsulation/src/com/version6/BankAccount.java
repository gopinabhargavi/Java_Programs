package com.version6;
public class BankAccount {
	private String accountNumber;
	private String name;
	private double balance;
	private static final double MINIMUM_BALANCE = 1000.00;
	
	public static double getMinimumBalance() {
		return MINIMUM_BALANCE;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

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
