package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class DriverCustomerAccount {

	public static void main(String[] args) {

		TreeSet<CustomerAccount> accounts = new TreeSet<CustomerAccount>();

		accounts.add(new CustomerAccount(105, "Rahul", 50000, 10));
		accounts.add(new CustomerAccount(102, "Amit", 80000, 15));
		accounts.add(new CustomerAccount(103, "Priya", 50000, 20));
		accounts.add(new CustomerAccount(101, "Neha", 80000, 15));
		accounts.add(new CustomerAccount(106, "Ravi", 30000, 8));
		accounts.add(new CustomerAccount(104, "Karan", 50000, 20));
		accounts.add(new CustomerAccount(107, "Pooja", 30000, 12));
		accounts.add(new CustomerAccount(108, "Mohan", 80000, 10));

		for (CustomerAccount c : accounts) {
			System.out.println(c);
		}
		System.out.println("Total accounts:" + accounts.size());
	}
}
