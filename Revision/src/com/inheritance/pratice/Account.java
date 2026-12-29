package com.inheritance.pratice;

public class Account {

	private String holderName;
	private double balance;

	public Account(String holderName, double balance) {
		super();
		this.holderName = holderName;
		this.balance = balance;
	}

	public String getHolderName() {
		return holderName;
	}

	public double getBalance() {
		return balance;
	}

	protected void setBalance(double balance) {

		this.balance = balance;
	}

	public void deposite(double amount) {

		balance = balance + amount;
	}

	public void withdraw(double amount) {

		if (amount <= balance) {
			balance = balance - amount;
		} else {
			System.out.println("Insufficient balance");
		}
	}
}
