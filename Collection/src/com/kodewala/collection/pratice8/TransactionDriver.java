package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class TransactionDriver {

	public static void main(String[] args) {

		LinkedHashSet<Integer> transaction = new LinkedHashSet<Integer>();

		System.out.println("Transaction IDs:");
		transaction.add(5001);
		transaction.add(5002);
		transaction.add(5003);
		transaction.add(50001);
		transaction.add(5004);
		transaction.add(5002);
		System.out.println(transaction);

	}
}
