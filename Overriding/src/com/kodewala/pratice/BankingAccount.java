package com.kodewala.pratice;

public class BankingAccount {
    void calculateInterest() {
    	System.out.println("calculate Interest");
    }
}
class  SavingsAccount extends BankingAccount{
	void  calculateInterest() {
		System.out.println("Saving account interest calculated");
	}
}