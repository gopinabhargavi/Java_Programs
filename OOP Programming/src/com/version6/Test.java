package com.version6;
public class Test {
	public static void main(String[] args) {
		BankAccount account = new BankAccount();
		account.accountNumber = "2032365589";
		account.name = "Bhargavi";
		
		account.getDetails();
		
		account.withDraw(10000.00);
		
		account.deposit(52000.00);
		
		account.getDetails();
		
		account.withDraw(52000.00);
		
		account.withDraw(50000.00);
		
		account.getDetails();

	}

}
