package com.kodewala.pratice3;

public class BankAccount {

	private int accountNumber;
	private String accountHolderName;
	private double balance;

	private BankAccount(int accountNumber, String accountHolderName, double balance) {

		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}

	public static BankAccount createAccount(int accountNumber, String accountHolderName, double balance) {
		return new BankAccount(accountNumber, accountHolderName, balance);
	}

	public void displayAccountDetails() {
		System.out.println("Account Number:" + accountNumber);
		System.out.println("Balance:"+balance);
	}
}
