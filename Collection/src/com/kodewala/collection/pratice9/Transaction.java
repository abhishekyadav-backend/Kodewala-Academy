package com.kodewala.collection.pratice9;

import java.util.concurrent.ForkJoinPool;

public class Transaction implements Comparable<Transaction> {

	int transctionId;
	String customerName;
	int amount;

	public Transaction(int transctionId, String customerName, int amount) {
		super();
		this.transctionId = transctionId;
		this.customerName = customerName;
		this.amount = amount;
	}

	@Override
	public int compareTo(Transaction t) {

		int result = Integer.compare(this.amount, t.amount);

		if (result == 0) {
			return Integer.compare(this.transctionId, t.transctionId);
		}
		return result;
	}

	@Override
	public String toString() {
		return transctionId + " -" + customerName + "-" + amount;
	}

}
