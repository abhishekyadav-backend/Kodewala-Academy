package com.kodewala.exception.pratice4;

public class BankService {

	public void withdraw(BankAccount account, int amount) {

		try {
			if (amount > account.balance) {
				throw new ArithmeticException("Insufficient Balance");
			}
			account.balance = account.balance - amount;
			System.out.println("Withdrawal Successful");
			System.out.println("Remaining Balance :" + account.balance);
		} catch (ArithmeticException e) {
			System.out.println("Transcation Failed:" + e.getMessage());
		}

	}

	public static void main(String[] args) {

		BankAccount account = new BankAccount();
		BankService service = new BankService();
		service.withdraw(account, 2000);
	}
}