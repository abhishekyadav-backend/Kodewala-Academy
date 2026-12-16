package com.kodewala.collection.pratice11;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class BankingAccount {

	public static void main(String[] args) {

		HashMap<Integer, String> accounts = new HashMap<>();

		accounts.put(1001, "Rahul");
		accounts.put(1001, "Amit");
		accounts.put(1001, "Priya");
		accounts.put(1001, "Neha");

		Set<Map.Entry<Integer, String>> entrySet = accounts.entrySet();

		Iterator<Map.Entry<Integer, String>> itr = entrySet.iterator();

		while (itr.hasNext()) {

			Map.Entry<Integer, String> entry = itr.next();
			
			System.out.println("Account Number:" + entry.getKey() + "Customer Name:" + entry.getValue());
		}
	}
}
