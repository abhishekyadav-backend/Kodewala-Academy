package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class DriverTransaction {

	public static void main(String[] args) {

		TreeSet<Transaction> transactions = new TreeSet<Transaction>();

		transactions.add(new Transaction(105, "Rahul", 5000));
		transactions.add(new Transaction(102, "Amit", 2000));
		transactions.add(new Transaction(103, "Ravi", 5000));
		transactions.add(new Transaction(101, "Priya", 1000));
		transactions.add(new Transaction(106, "Neha", 3000));
		transactions.add(new Transaction(105, "karan", 5000));

		for (Transaction t : transactions) {
			System.out.println(t);
		}
	}
}
