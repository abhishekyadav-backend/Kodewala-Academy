package com.kodewala.exception.pratice1;

public class AccountTransaction {
	public static void main(String[] args) {

		String accountHolder = "Abhishek";
		int balance = 50000;
		int[] transcationIds = { 101, 102, 103 };

		try {

			System.out.println("Transaction START");
			System.out.println(accountHolder.length());

			try {
				int remainingBalance = balance / 0;
				System.out.println(remainingBalance);
			} catch (ArithmeticException e) {
				System.out.println("Invalid transaction calculation");
			}
			try {
				System.out.println(transcationIds[5]);
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Invalid transaction");
			}
			System.out.println("Trancation END");
		} catch (NullPointerException e) {
			System.out.println("Account holder details missing");
		}
	}
}