package com.kodewala.pratice10;

import java.util.HashMap;

import java.util.Map;

public class Mappratice4 {

	public static void main(String[] args) {

		Map<Integer, Integer> accounts = new HashMap<>();

		accounts.put(101, 50000);
		accounts.put(102, 75000);
		accounts.put(103, 25000);

		for (Map.Entry<Integer, Integer> entry : accounts.entrySet()) {

			System.out.println("Customer ID:" + entry.getKey());
			System.out.println("Account Balance:" + entry.getValue());

			System.out.println("--------------------");

			System.out.println("Toatal Customers" + accounts.size());
		}
	}
}
