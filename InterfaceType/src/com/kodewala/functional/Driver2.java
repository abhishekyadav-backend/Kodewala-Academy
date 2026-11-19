package com.kodewala.functional;

public class Driver2 {
	public static void main(String[] args) {  // this is a lambda Expression
		IAccount2 account2 = () -> {
			System.out.println("Opening Account ....");
		};
		account2.openAccount();
	}
}