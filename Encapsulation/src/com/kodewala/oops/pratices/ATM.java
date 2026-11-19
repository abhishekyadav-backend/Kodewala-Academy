package com.kodewala.oops.pratices;

public class ATM {

	private double balance = 1000;
	private String pin ="12345";
	
	public void withdraw(double amountToWithdraw,String enteredPin) {
		System.out.println("current Balance:"+balance);
		if (enteredPin.equals(pin) && amountToWithdraw<=balance) {
			balance = balance-  amountToWithdraw;
			System.out.println("Balance post Withdraw:"+balance);
		}else {
			System.out.println("Error Incorrect PIN or insufficient fund.");
		}
	}
	public void deposite(double amount, String enteredPin) {
		if (enteredPin.equals(pin)) {
			balance = balance+amount;
			System.out.println("$"+amount+"deposite.New balance :$"+balance);
		}else {
			System.out.println("Error :Incorrect PIN");
		}
	}
}
