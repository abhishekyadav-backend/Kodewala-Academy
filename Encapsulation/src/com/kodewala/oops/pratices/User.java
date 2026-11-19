package com.kodewala.oops.pratices;

public class User {
public static void main(String[] args) {
	ATM atm = new ATM();
	//atm.balance=12000; // not allowed to acces balance directly.This is encapsulataed
	atm.deposite(120, "12345"); // created PIN ,valid deposited
	atm.withdraw(200, "12345"); // created PIN , valid withdrawal
}
}
