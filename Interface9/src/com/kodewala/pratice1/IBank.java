package com.kodewala.pratice1;

public interface IBank {

	static void transferMoney() {
		System.out.println("Transfer Money");
		
		validateAccount();
	}

	private static void validateAccount() {
      
		System.out.println("ValidateAccount");
		
		
	}
}
