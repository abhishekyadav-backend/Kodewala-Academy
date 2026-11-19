package com.kodewala.pratice.hierarchical;

public class BankAccount {
  String accountNumber;
  double balance ;
  public BankAccount(String accountNumber, double balance) {
	super();
	this.accountNumber = accountNumber;
	this.balance = balance;
  }
  public void displayBankAccount() {
	  System.out.println("Account Number"+accountNumber);
	  System.out.println("Balance:"+balance);
  }
}
