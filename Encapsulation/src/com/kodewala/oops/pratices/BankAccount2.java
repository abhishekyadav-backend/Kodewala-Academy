package com.kodewala.oops.pratices;

public class BankAccount2 {

	private double balance;

	public void deposite(double amount) {
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Deposite:" + amount);
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("Withdraw :" + amount);
		} else {
			System.out.println("Insufficient Balance");
		}
	}

	public double getBalance() {
		return balance;                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             
	}
}
