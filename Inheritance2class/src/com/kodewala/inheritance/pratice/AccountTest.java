package com.kodewala.inheritance.pratice;

public class AccountTest {
public static void main(String[] args) {
	
	CurrentAccount currentAccount = new CurrentAccount(50000.0);
	
	currentAccount.displayAccountType();
	currentAccount.displayBalance();
	currentAccount.deposit(2000.0);
	
	currentAccount.deposit(-500);
	currentAccount.displayBalance();
}
}
