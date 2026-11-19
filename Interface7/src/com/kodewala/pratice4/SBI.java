package com.kodewala.pratice4;

public class SBI implements IBank {

	private double balance = 0;

	@Override
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Deposite:" + amount);

	}

	@Override
	public void withdraw(double amount) {
		if (amount <= balance) {
			balance = balance - amount;
			System.out.println("withdrawn" + amount);
		} else {
			System.out.println("Insufficient balance :");
		}

	}

	@Override
	public void checkBalance() {
		System.out.println("Available Balance :" + balance);
	}

}