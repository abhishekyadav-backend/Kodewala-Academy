package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class BankAccountMgmt {
	public static void main(String[] args) {

		ArrayList<Integer> acc = new ArrayList<Integer>();
		// Add account Number
		acc.add(101);
		acc.add(102);
		acc.add(103);
		acc.add(104);
		acc.add(105);

		// remove Account Number 103
		acc.remove(Integer.valueOf(103));

		// Add New Account Number
		acc.add(106);

		boolean exits = acc.contains(102);

		// Print all account numbers
		System.out.println("Print all Acount Number");

		for (Integer account : acc) {
			System.out.println(account);
		}
		System.out.println("Acount 102 exists:" + exits);
		System.out.println("Total Acount:" + acc.size());
	}
}
