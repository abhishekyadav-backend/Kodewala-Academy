package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class UniquePayments2 {

	public static void main(String[] args) {

		LinkedHashSet<String> payments = new LinkedHashSet<>();

		payments.add("TXN101");
		payments.add("TXN102");
		payments.add("TXN101");
		payments.add("TXN104");

		System.out.println("Is TXN103 " + payments.contains("TXN103"));

		for (String id : payments) {
			System.out.println(id);
		}
	}
}
