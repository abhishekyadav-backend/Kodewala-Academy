package com.kodewala.exception.pratice3;

public class BankDriver {
	public static void main(String[] args) {

		BankService service = new BankService();

		int balance = 5000;
		int amount = 2000;

		try {
			service.withdrawMoney(balance, amount);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Transcction completed");
		}
	}
}
