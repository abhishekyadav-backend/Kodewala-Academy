package com.kodewala.exception5;

import javax.naming.InsufficientResourcesException;

public class PaymentMgmt {
 
	public void dopayment(String account, int amount) {
		// check balance
		try {
			checkBalance(account,amount);
		}
		catch (InsufficientBalanceException e) {
			throw new FundTransferException("You do not have enough balance OR"
		                        + "in case you have opend the account recently"
		                        +"please wait for before 24rs before doing fund tranfer");
			
		}
	}
	private boolean checkBalance(String account, int amount)throws FundTransferException {
		boolean checkBalanceStatus = false;
		int balance = 100;// from database
		if(amount>balance) {
			// balance is note enough
			throw new InsufficientBalanceException(account+"does not have enough balance and curent balance is"+balance);
		}else {
			// allow to transfer fund
			checkBalanceStatus = true;
		}
		return checkBalanceStatus;
	}
}
