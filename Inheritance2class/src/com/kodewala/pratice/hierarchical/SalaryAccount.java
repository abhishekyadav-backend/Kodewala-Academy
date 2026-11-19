package com.kodewala.pratice.hierarchical;

public class SalaryAccount extends Account {

	public SalaryAccount(String accountNumber, double balance) {
		super(accountNumber, balance);
	}
   
	@Override 
	public double calculateInterest() {
		return getBalance()*0.05;
	}
}
