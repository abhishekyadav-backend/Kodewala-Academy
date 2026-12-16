package com.kodewala.collection.pratice12;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class BankAccount {

	public static void main(String[] args) {

		// Step 1: Create ConcurrentHashMap
		ConcurrentHashMap<Integer, String> accounts = new ConcurrentHashMap<>();

		// Step 2: Add account details
		accounts.put(1001, "Rahul");
		accounts.put(1002, "Amit");
		accounts.put(1003, "Priya");

		// Step 3: Create Iterator using entrySet()
		Iterator<Map.Entry<Integer, String>> itr = accounts.entrySet().iterator();

		// Step 4: Iterate through the Map
		System.out.println("Itrator OutPut:");

		while (itr.hasNext()) {

			Map.Entry<Integer, String> entry = itr.next();
			System.out.println(entry.getKey() + " : " + entry.getValue());
		
			// Step 5: Add new account during iteration
			if (entry.getKey() == 1002)
			{
				accounts.put(1004, "Neha");
			}
		}
		// Step 6: Print updated Map
		System.out.println("\n Update Map:");

		for (Map.Entry<Integer, String> entry : accounts.entrySet()) {

			System.out.println(entry.getKey() + " :" + entry.getValue());
		}
	}
}
