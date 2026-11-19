package com.kodewala.pratice.hierarchical;

public class CurrentAccount extends BankAccount {
   double overdraftLimit;

   public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
	super(accountNumber, balance);
	this.overdraftLimit = overdraftLimit;
   }
   public void displayCurrentAccount() {
	   displayBankAccount();
	   System.out.println("Overdraft Limit:"+overdraftLimit);
   }
}
