package com.interface7;

public interface Withdraw {

	void withdrawMoney(double amount);
}

interface Balance {
	void checkBalance();
}

class ATM implements Withdraw, Balance {

	private double balance = 10000;

	@Override
	public void checkBalance() {
		System.out.println("Available balance:" + balance);
	}

	@Override
	public void withdrawMoney(double amount) {
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
			System.out.println("Withdraw Successful:" + amount);
		} else {
			System.out.println("Insufficient balance");
		}
	}

	public static void main(String[] args) {

		ATM atm = new ATM();

		Withdraw withdraw = atm;
		Balance balance = atm;

		withdraw.withdrawMoney(200);
		balance.checkBalance();
	}
}