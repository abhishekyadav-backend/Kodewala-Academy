package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class TransctionMangt {

	public static void main(String[] args) {

		ArrayList<Integer> transactions = new ArrayList<Integer>();

		transactions.add(5000);
		transactions.add(2000);
		transactions.add(3000);
		transactions.add(5000);
		transactions.add(1000);

		transactions.remove(Integer.valueOf(2000));
		
		int index = transactions.indexOf(3000);

		if (index != -1) {
			transactions.set(index,3500);
		}
		boolean exist = transactions.contains(5000);

		System.out.println("Transaction:" + transactions);
		System.out.println("5000 exists:" + exist);

		int total = 0;
		for (Integer amount : transactions) {

			total = total + amount;
		}
		System.out.println("Toatal Amount:" + total);

		System.out.println("Total Transction:" + transactions.size());
	}
}
