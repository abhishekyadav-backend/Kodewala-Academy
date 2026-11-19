package com.kodewala.pratice1;

public interface IBanking {

	static void depositeMoney() {
		validateAccount();
		System.out.println(" Money Deposite  Successfully");
	}

	static void withdrawMoney() {
		validateAccount();
		System.out.println("Money Withdraw Successfully");
	}

	private static void validateAccount() {
		System.out.println(" Account validate Successfully");
	}

}
