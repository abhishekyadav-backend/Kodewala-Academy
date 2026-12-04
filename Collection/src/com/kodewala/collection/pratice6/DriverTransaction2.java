package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class DriverTransaction2 {

	public static void main(String[] args) {

		Set<Transaction2> transaction = new HashSet<>();

		transaction.add(new Transaction2("TXN101", "Abhishek"));
		transaction.add(new Transaction2("TXN102", "Amit"));
		transaction.add(new Transaction2("TXN103", "Rahul"));
		transaction.add(new Transaction2("TXN104", "Rohit"));
		transaction.add(new Transaction2("TXN105", "Ankit"));
		transaction.add(new Transaction2("TXN106", "Neha"));
		transaction.add(new Transaction2("TXN107", "Priya"));

		System.out.println("Unique Transaction:");

		for (Transaction2 transaction2 : transaction) {
			System.out.println(transaction);
		}
		System.out.println("Toatal unique transctions:" + transaction.size());
	}
}
