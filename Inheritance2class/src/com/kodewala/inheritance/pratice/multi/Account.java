package com.kodewala.inheritance.pratice.multi;

public class Account {
	public void wichOne() {
		System.out.println("kodewala");
	}
}

class SavingAccount extends Account {
	public void what() {
		System.out.println("Academy");
	}
}

class PremiumSavingAccount extends SavingAccount {
	public void where() {
		System.out.println("Banglore");
	}

	public static void main(String[] args) {
		PremiumSavingAccount pAccount = new PremiumSavingAccount();
		pAccount.wichOne();
		pAccount.what();
		pAccount.where();
	}
}