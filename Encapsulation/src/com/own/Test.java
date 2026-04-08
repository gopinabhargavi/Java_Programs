package com.own;
public class Test {
    public static void main(String[] args) {
        Bank account = new Bank();
        
        account.setAccountNumber("12345");
        account.setName("Bharu");
        System.out.println("-------------------");

        account.setAccountNumber("123456789012");
       account.setName("Bhargavi Gopina");
        account.getDetails();

        System.out.println("-------------------");

        account.deposit(10000);

        account.withdraw(20000);

        System.out.println("-------------------");

        account.getDetails();
    }
}