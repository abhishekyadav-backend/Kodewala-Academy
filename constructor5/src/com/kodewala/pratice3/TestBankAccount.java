package com.kodewala.pratice3;

public class TestBankAccount {
   
	public static void main(String[] args) {
		
		BankAccount account =  BankAccount.createAccount(102,"Abhishek",55000000);
		
		 account.displayAccountDetails();
	}
   

 }