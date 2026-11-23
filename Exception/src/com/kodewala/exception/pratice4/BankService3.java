package com.kodewala.exception.pratice4;

public class BankService3 {

	public void withdraw(int balance, int withdrawAmount ) throws InsufficientBalanceException {
		
		
		if (withdrawAmount >balance ) {
			
			throw  new InsufficientBalanceException("Insufficient Balance");
		}  
		
		int remaingBalance = balance - withdrawAmount;
		
		System.out.println("Withdrawal Successful");
		System.out.println("Remaining Balance:"+remaingBalance);
	}
}   
