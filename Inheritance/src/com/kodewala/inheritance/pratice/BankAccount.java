package com.kodewala.inheritance.pratice;

public class BankAccount {
  String accountNumber;
  double balance;
  
  public BankAccount(String accountNumber, double balance) {
	super();
	this.accountNumber = accountNumber;
	this.balance = balance;
  }
 void displayAccountDetails() {
	 System.out.println("Account Number:"+accountNumber);
	 System.out.println("Balance:"+balance);
 } 
}
  class SavingsAccount extends BankAccount{
	  double interstRate;

	  public SavingsAccount(String accountNumber, double balance, double interstRate) {
		super(accountNumber, balance);
		this.interstRate = interstRate;
	  }
	  void displaySavingsAccountDetails() {
		  displayAccountDetails();
		  System.out.println("Interest Rate:"+interstRate+"%");
	  }
  }
