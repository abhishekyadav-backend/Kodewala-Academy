package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class TransactionAmount {

	public static void main(String[] args) {

		TreeSet<Integer> amounts = new TreeSet<Integer>();
		amounts.add(5000);
		amounts.add(2000);
		amounts.add(1000);
		amounts.add(5000);
		amounts.add(3000);
		amounts.add(8000);

		for (Integer amount : amounts) {
			System.out.println(amount);
		}
		
		System.out.println("Higher than 3000:" + amounts.higher(3000));
		System.out.println("Lower than 5000:" + amounts.lower(5000));
		System.out.println("Celling than 3000:"+amounts.ceiling(3000));
		System.out.println("Floor than 3000:"+amounts.floor(3000));
	}
}
