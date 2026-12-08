package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class TransactionsDetails {

	public static void main(String[] args) {

		TreeSet<Integer> transaction = new TreeSet<Integer>();

		transaction.add(501);
		transaction.add(203);
		transaction.add(405);
		transaction.add(102);
		transaction.add(501);
		transaction.add(305);

		for (Integer id : transaction) {
			System.out.println(id);
		}
	}
}
