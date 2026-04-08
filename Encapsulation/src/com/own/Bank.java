package com.own;
public class Bank {
    private String accountNumber;
    private String name;
    private double balance;
    private static final double MINIMUM_BALANCE = 1000.00;

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.equals("")) {
            System.out.println("Account number cannot be null or empty.");
        }else if (accountNumber.length() != 12) {
            System.out.println("Account number must be exactly 12 characters.");
        }else {
            this.accountNumber = accountNumber;
        }
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setName(String name) {
        if (name == null || name.equals("")) {
            System.out.println("Name cannot be null or empty.");
        }else if (name.length() < 8 || name.length() > 32) {
            System.out.println("Name length must be between 8 and 32 characters.");
        }else {
            this.name = name;
        }
    }
    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
        }else {
            balance += amount;
            System.out.println("Deposit successful. Updated Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        }else if (balance - amount >= MINIMUM_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining Balance: " + balance);
        }else {
            System.out.println("Insufficient funds. Minimum balance must be maintained.");
        }
    }

    public void getDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + name);
        System.out.println("Balance: " + balance);
    }
}