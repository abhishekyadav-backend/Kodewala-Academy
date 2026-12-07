package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class UPITransaction {

	public static void main(String[] args) {

		LinkedHashSet<String> transctions = new LinkedHashSet<>();

		transctions.add("UPI101");
		transctions.add("UPI102");
		transctions.add("UPI103");
		transctions.add("UPI104");
		transctions.add("UPI105");
		transctions.add("UPI106");

		transctions.remove("UPI103");

		System.out.println("UPI105 exits:" + transctions.contains("UPI105"));
		System.out.println("Total transction:" + transctions.size());

		for (String id : transctions) {
			System.out.println(id);
		}

	}
}
