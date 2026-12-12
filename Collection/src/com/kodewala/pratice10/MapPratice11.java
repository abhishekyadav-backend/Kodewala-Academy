package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class MapPratice11 {

	public static void main(String[] args) {

		Map<Integer, String> transctions = new HashMap<>();

		transctions.put(1001, "PENDING");
		transctions.put(1002, "PENDING");
		transctions.put(100, "FAILED");

		transctions.replace(1001, "SUCCESS");
		transctions.replace(1002, "SUCCESS");

		transctions.replace(1004, "SUCCESS");

		System.out.println("All Transction"+transctions);

		System.out.println("Transaction 1001 : " + transctions.get(1001));

	}
}
