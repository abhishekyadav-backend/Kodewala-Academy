package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.security.auth.login.AccountException;

public class MapPratice8 {

	public static void main(String[] args) {

		Map<Integer, Integer> customers = new HashMap<Integer, Integer>();

		customers.put(101, 50000);
		customers.put(102, 75000);
		customers.put(103, 250000);
		customers.put(104, 90000);

		System.out.println("Customer IDs:" + customers.keySet());

		for (Integer customerId : customers.keySet()) {
			System.out.println("Customer ID:" + customerId);
		}
		System.out.println("Total Customer:" + customers.size());

		System.out.println("Customer 103 Exists:" + customers.containsKey(103));
	}
}
