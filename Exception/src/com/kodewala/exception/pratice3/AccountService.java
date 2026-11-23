package com.kodewala.exception.pratice3;

public class AccountService {

	public void withdraw(int balance, int amount) throws  InsufficientBalanceException {

		if (amount <= 0) {
			throw new IllegalArgumentException("Invalid withdrawal amount");

		}if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient account balance");
		
		}
		int remainingBalance = balance - amount;
		System.out.println("Writhdrawal successful");
		System.out.println("Remaining Balance: " + remainingBalance);
	}
}
  