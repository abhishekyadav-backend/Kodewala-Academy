package com.kodewala.inheritance.pratice;

public class BankAccountTest {
	public static void main(String[] args) {

		SavingsAccount savingsAccount = new SavingsAccount("154582133132", 55454, 5);
		
		savingsAccount.displayBankAccountDetail();
		savingsAccount.displaySavingAccountDetail();
	}
}
