package com.kodewala.inheritance.pratice;

public class BankAccount {
	String accountNumber;
	double balance;

	public BankAccount(String accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	void displayBankAccountDetail() {
		System.out.println("Account Number:" + accountNumber);
		System.out.println("Balance:" + balance);
	}
}

class SavingsAccount extends BankAccount {
	double interrestRate;

	public SavingsAccount(String accountNumber, double balance, double interrestRate) {
		super(accountNumber,balance);
		this.interrestRate = interrestRate;
	}

	void displaySavingAccountDetail() {
		System.out.println("InterrestRate:" + interrestRate);
	}

}