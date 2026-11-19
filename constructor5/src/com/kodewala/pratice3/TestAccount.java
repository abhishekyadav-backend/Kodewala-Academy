package com.kodewala.pratice3;

public class TestAccount {
   
	public static void main(String[] args) {
		
		Account a1 = new Account();
		Account a2 = new Account (101,"Abhishek");
		Account a3 = new Account(103,"Rahul,5000000");
		
		a1.displayAccountDetails();
		a2.displayAccountDetails();
		a3.displayAccountDetails();
	}
}
