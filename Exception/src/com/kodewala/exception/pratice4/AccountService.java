package com.kodewala.exception.pratice4;

public class AccountService {

	public void  validateAccount(String accountNumber) throws  InvalidAccountException {
	
	if (accountNumber == null |accountNumber.matches("\\d{10}")) {
		
		throw new InvalidAccountException("Invalid account number");
	}	
	System.out.println("Account Number is valid ");
 }
}
