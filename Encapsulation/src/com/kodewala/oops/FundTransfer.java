package com.kodewala.oops;

public class FundTransfer {
     
     String accountHolderName;
     String  accountNumber;
     private int balance;
	 public FundTransfer(String accountHolderName, String accountNumber, int balance) {
		super();
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	 }
	// public void doCredit (int _amount) {
		// if (_amount>0) {
			 
			// balance = balance +_amount;
		// }
	 //}
	 public  void  doPositive(int _amount) {
		 if (_amount>0) {
			 balance = balance+_amount;
		 } else {
			if(_amount<=balance) {
				balance = balance + _amount;
			}else {
				System.out.println("Amount is not greater then or equal to the balance");
			}
		}
	 }
	 public double  getBalance() {
		 return balance;
	 }
}
