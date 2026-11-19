package com.kodewala.oops;

public class Payment {
	private int balance; // Data or variable

	public Payment(int balance) {
		super();
		this.balance = balance;
	}

	// setter
	public void doDebit(int _amount) {
		// Modifying the data
		balance = balance - _amount;
	}
     //setter
	public void doCreadit(int _amount) {
		if (_amount > 0) {
			// Modifying the data
			balance = balance + _amount;
		}
	}

	public int getBalance() {

		return balance;
	}
}
