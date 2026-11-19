package com.kodewala.pratice4;

public class BankTest {
	public static void main(String[] args) {

		IBank s1 = new SBI();
		System.out.println("SBI Account");
		
		s1.deposit(5000);
		s1.withdraw(2000);
		s1.checkBalance();
		System.out.println();
		
		IBank s2 = new HDFC();
		System.out.println("HDFC Account");
		s2.deposit(100000);
		s2.withdraw(30000);
		s2.checkBalance();
	}
}
