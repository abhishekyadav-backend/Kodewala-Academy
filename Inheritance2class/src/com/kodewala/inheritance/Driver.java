package com.kodewala.inheritance;

class Account {
	public void openAccount(String userId, String email) { // x=--->x+1
		System.out.println("Account.openAccount()");
	}
}

class SavingAccount extends Account {
	@Override // changing the super class method's functionalities
	public void openAccount(String userId, String email) {
		System.out.println("SavingAccount.openAccount()");
	}
}

class srCitAccount extends SavingAccount {
	@Override
	public void openAccount(String userId, String email) {
		System.out.println("srCitAccount.openAccount");
	}
}

class PensionAccount extends srCitAccount {
	@Override
	public void openAccount(String userId, String email) {
		System.out.println(" PensionAccount .openAccount()");
	}
}

public class Driver {
	public static void main(String[] args) {

	}
}