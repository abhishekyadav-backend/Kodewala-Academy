package com.kodewala.exception4;

public class PaymentMgmt {
    
	public void dopayment(String account, int amount) {
		try {
			checkBalance (account,amount);
		} catch (InsufficientBalanceException e) {
			throw new FundTransferExceotion("You do not enough balance oR"+"in case you opend the acount recentlty ,"+"please wiat for 24rs before doing fund transfer ");
	}
}
 private boolean checkbalance (String accountString , int amount)throws InsuficientBalanceException {
	 boolean checkbalance = false;
	 int balance = 10000;
	 if (amount> balance ) {
		  
		 // balance is not encough
		 throw new 
	}
	 }
 }