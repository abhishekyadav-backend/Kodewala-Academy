package com.kodewala.pratice.hierarchical;

public class Current  extends Account{

	public Current(String accountNumber, double balance) {
		super(accountNumber, balance);
	}
   @Override 
   public double calculateInterest() {
	   return getBalance()*0.02;
   }
}
