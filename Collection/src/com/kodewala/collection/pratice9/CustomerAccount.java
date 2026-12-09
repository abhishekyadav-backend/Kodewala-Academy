package com.kodewala.collection.pratice9;

public class CustomerAccount implements Comparable<CustomerAccount> {

	int accountNumber;
	String customerName;
	int balance;
	int transcationCount;

	public CustomerAccount(int accountNumber, String customerName, int balance, int transcationCount) {
		super();
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.balance = balance;
		this.transcationCount = transcationCount;
	}

	@Override
	public int compareTo(CustomerAccount c) {

		int result = Integer.compare(c.balance, this.balance);
		if (result == 0) {
			result = Integer.compare(c.transcationCount, this.transcationCount);
		}
		if (result == 0) {
			result = Integer.compare(this.accountNumber, c.accountNumber);
		}
		return result;
	}

	@Override
	public String toString() {
		return accountNumber + " - " + customerName + "-Balance:" + balance + "Transaction:" + transcationCount;
	}
}
