package com.kodewala.oops.pratices;

public class BankAccount2User {
	public static void main(String[] args) {
         
		BankAccount2 account  = new BankAccount2();
		account.deposite(5000);
		account.withdraw(10000);
		System.out.println("Current Balance:"+account.getBalance());
		
		account.withdraw(10000);
		System.out.println("Current Balance: "+account.getBalance());
	}
}
