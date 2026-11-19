package com.kodewala.oops.pratices;

class BankAccount {
	private double balance; // private data member

	public BankAccount(double balance) {
		this.balance = balance;
	}

	public double getBalance() { // getter method to view balance(read -only access)
		return balance;
	}

	public void deposite(double amount) { // methid to deposite money
		if (amount > 0) {
			balance += amount;
			System.out.println("Deposited" + amount);
		} else {
			System.out.println("Invalide amount");
		}
	}

	public void withdraw(double amount) { // method to withdraw money with security check
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("withdraw" + amount);
		} else {
			System.out.println("Insufficient funds or invalide amount");
		}
	}
}
