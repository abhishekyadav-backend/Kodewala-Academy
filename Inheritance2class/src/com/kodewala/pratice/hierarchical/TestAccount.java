package com.kodewala.pratice.hierarchical;

public class TestAccount {

	public static void main(String[] args) {

		//Account[] accounts = { new Savings(101, 10000), new Current(102, 20000), new SalaryAccount(103, 30000) };

		Account[] accounts = null;
		for (Account account : accounts) {
			account.displayDetails();
			System.out.println("--------------------");
		}
	}
}
