package com.kodewala.collection.pratice13;

import java.awt.RenderingHints.Key;
import java.util.concurrent.ConcurrentHashMap;

public class BankingMngt {

	public static void main(String[] args) {

		ConcurrentHashMap<Integer, Integer> bankBalance = new ConcurrentHashMap<>();

		bankBalance.put(1001, 50000);
		bankBalance.put(1002, 75000);
		bankBalance.put(1003, 90000);

		bankBalance.putIfAbsent(1004, 60000);
		bankBalance.putIfAbsent(1001, 80000);
		bankBalance.compute(1002,(Key,oldBalance)--> oldBalance + 5000);
	}
}
