package com.kodewala.pratice.hierarchical;

public class Account {
	private String accountNumber;
	private double balance;

	public Account(String accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public String getAccouuntNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public double calculateInterest() {
		return 0.0;
	}

	public void displayDetails() { 
		System.out.println("Account Number:"+getAccouuntNumber());
		System.out.println("Balance:"+getBalance());
		System.out.println("Balance:"+calculateInterest());
	}
}
