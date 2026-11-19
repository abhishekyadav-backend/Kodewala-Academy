package com.kodewala.oops.pratices;

public class BankAccount3 {
	private double balance;

	public void deposite(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Deposite successful");
		} else {
			System.out.println("Invalide deposite amount");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("withdrawal successful");
		} else {
			System.out.println("Insufficient balance");
		}
	}

	public double getBalance() {
		return balance;
	}
}
