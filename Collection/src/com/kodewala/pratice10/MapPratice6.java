package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class MapPratice6 {

	public static void main(String[] args) {

		Map<Integer, String> transactions = new HashMap<>();

		transactions.put(1001, "SUCCESS");
		transactions.put(1001, "PENDING");
		transactions.put(1001, "FAILED");
		transactions.put(1001, "SUCCESS");

		System.out.println("SUCCESS Exists:" + transactions.containsValue("SUCCESS"));

		System.out.println("CANCELLED:" + transactions.containsValue("CANCELLED"));

		System.out.println("PENDING Exist:" + transactions.containsValue("PENDING"));
		System.out.println("All Transction:" + transactions);

	}
}
