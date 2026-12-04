package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class HighestTransaction {
	public static void main(String[] args) {

		ArrayList<Integer> transactions = new ArrayList<Integer>();

		transactions.add(5000);
		transactions.add(12000);
		transactions.add(8000);
		transactions.add(15000);
		transactions.add(12000);
		transactions.add(9000);
		System.out.println("Transactions:" + transactions);

		int highest = Integer.MIN_VALUE;
		int secondHigest = Integer.MIN_VALUE;

		for (int amount : transactions) {
			if (amount > highest) {

				secondHigest = highest;

				highest = amount;

			} else if (amount < highest && amount > secondHigest) {
				secondHigest = amount;
			}
		}
		System.out.println("Higest Transction:" + highest);
		System.out.println("Second Highest Transction:" + secondHigest);
	}
}
