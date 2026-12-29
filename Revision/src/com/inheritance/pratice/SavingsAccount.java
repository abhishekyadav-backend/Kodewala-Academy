package com.inheritance.pratice;

public class SavingsAccount extends Account {

	public SavingsAccount(String holderName, double balance) {
		super(holderName, balance);

	}

	@Override
	public void withdraw(double amount) {
		if (getBalance() - amount >= 1000) {

			setBalance(getBalance() - amount);
		} else {
			System.out.println("Minimum balance 10000 requried");
		}
	}
}
