package com.ecapsulation;

import java.security.PublicKey;

public class BankAccount {

	private final String accountnumber;
	private final String holderName;
	private double balance;

	public BankAccount(String accountnumber, String holderName) {
		super();
		this.accountnumber = accountnumber;
		this.holderName = holderName;
	}

	public String getAccountNumber() {
		return accountnumber;
	}

	public String getHoldername() {
		return holderName;
	}

	public double getBalance() {
		return balance;
	}

	public void deposite(double amount) {
		if (amount > 0) {
			balance += amount;
		} else {
			System.out.println("Invalide deposite amount:" + amount);
		}

	}

	public void withdraw(double amount) {

		if (amount <= 0) {
			System.out.println("Invalide withdrawal  amount" + amount);
		} else if (amount > balance) {
			System.out.println("Insufficient balance");
		} else {
			balance -= amount;
		}
	}

	public static void main(String[] args) {
		
		BankAccount acc = new BankAccount("Acc101","Rahul");  
		   acc.deposite(5000); 
		   acc.withdraw(2000);
		   acc.withdraw(10000);
		   acc.deposite(-40000);
		   
		   System.out.println("Account Number: " + acc.getAccountNumber());
			System.out.println("Holder Name: " + acc.getHoldername());
			System.out.println("Balance: " + acc.getBalance());
		}
	}

