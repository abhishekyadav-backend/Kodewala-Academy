package com.kodewala.pratice.hierarchical;

public class SavingsAccount  extends BankAccount{ 
	double interestRate;

	public SavingsAccount(String accountNumber, double balance, double interestRate) {
		super(accountNumber, balance);
		this.interestRate = interestRate;
	}
   public void displaySavingsAccount() {
	   displayBankAccount();
	   System.out.println("InterestRate:"+interestRate+"%");
   }
}
