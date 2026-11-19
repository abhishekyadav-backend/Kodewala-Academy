package com.kodwala.clone;

import javax.crypto.SealedObject;

public class BankAccount implements Cloneable {
 
	
	int accountNumber;
	String accountHoldername;
	double balance;
	public BankAccount(int accountNumber, String accountHoldername, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHoldername = accountHoldername;
		this.balance = balance;
	}
	public Object clone() throws CloneNotSupportedException{
		return super.clone();
	} 
}
