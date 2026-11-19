package com.kodewala.inheritance.pratice;

public class Account {

	private double balance;

	public Account(double balance) {
		if (balance >= 0) {
			this.balance = balance;
		} else {
			this.balance = 0;
		}
	}

	public void deposit(double amount) {
		if (amount >= 0) {
			balance = balance + amount;
			System.out.println("Deposite successful:" + amount);
		} else {
			System.out.println("Invalide deposite amount:");
		}
	}

	public void displayBalance() {
		System.out.println("Account Balance:" + balance);
	}
}

class CurrentAccount extends Account {
	public CurrentAccount(double balance) {
		super(balance);
	}

	public void displayAccountType() {
		System.out.println("Account Type: Current Account");
	}
}
