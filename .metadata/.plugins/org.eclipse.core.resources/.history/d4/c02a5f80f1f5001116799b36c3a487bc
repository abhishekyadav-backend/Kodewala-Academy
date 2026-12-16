package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class MapPratice9 {

	public static void main(String[] args) {

		Map<Integer, Integer> account = new HashMap<Integer, Integer>();

		account.put(101, 50000);
		account.put(102, 75000);
		account.put(101, 25000);
		account.put(102, 90000);

		System.out.println(" Account Balance:" + account.values());

		System.out.println(account);

		int totalBalance = 0;
		for (Integer balance : account.values()) {
			System.out.println("Balance:" + balance);

			totalBalance = totalBalance + balance;
		}
		System.out.println("Total Balance:" + totalBalance);

	}
}
