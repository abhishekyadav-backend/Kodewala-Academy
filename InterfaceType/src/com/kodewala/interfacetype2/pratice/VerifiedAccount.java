package com.kodewala.interfacetype2.pratice;

public class VerifiedAccount implements IFraundChecked {

	int accountNumber;
	String accountHolder;
	double balance;

	public VerifiedAccount(int accountNumber, String accountHolder, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

}
