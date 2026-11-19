package com.kodewala.pratice.hierarchical;

public class Savings extends Account  {

	public Savings(String accountNumber, double balance) {
		super(accountNumber, balance);
	} 
	@Override 
	public double calculateInterest() {
		return getBalance() *0.04;
	}

}
