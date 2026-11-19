package com.kodewala.pratice3;

public class Account {
   
	int  accountNumber;
	String accountHolderName;
	double balance;
	
	public Account() {
		
		this.accountNumber = 0;
		this.accountHolderName = "UNKNOWN";
		this.balance = 0.0;

	}

	public Account(int accountNumber, String accountHolderName) {

		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
	    this.balance = 100000;
	}

	public Account(int accountNumber, String accountHolderName, double balance) {
	      
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	} 
	void displayAccountDetails() {
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Account Holder:"+accountHolderName);
		System.out.println("Balance:"+balance);
		System.out.println();
	}
	
}
