package com.kodewala.pratice4;

public class HDFC implements IBank {

	private double balance = 0;

	@Override
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Deposited:" + amount);
	}

	@Override
	public void withdraw(double amount) {
		if (amount <= balance) {
			balance = balance - amount;
			System.out.println("Withdran:" + amount);
		} else {
			System.out.println("Insufficient balance :");
		}
	}

	@Override
	public void checkBalance() {
		System.out.println("Avaliable Balance:" + balance);

	}

}
