package com.kodewala.exception.pratice3;

public class BankService {

	public void withdrawMoney(int balance, int amount) {

		if (amount <= 0) {
			throw new IllegalArgumentException("Invalid withdrawal amount");
		}
		if (amount > balance) {
			throw new IllegalArgumentException("Insufficient balance");
		}
		int remainingBalance = balance - amount;
		System.out.println("Account Balance:" + balance);
		System.out.println("Withdrawal Amount:" + amount);
		System.out.println("Remaining Balance:" + remainingBalance);
	}

}
