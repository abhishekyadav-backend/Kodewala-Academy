package com.kodewala.pratice;

class Bank {
	void calculateInterest() {
		System.out.println("General Bank Interest");
	}
}

class SavingsBank extends Bank {

	void calculateInterest() {
		System.out.println("Savings Bank Interrest: 4%");
	}
}

class FixedDeposite extends Bank {
     @Override
	void calculateInterest() {

		System.out.println("Fixed Deposit Bank Interest:7%");
	}
}
