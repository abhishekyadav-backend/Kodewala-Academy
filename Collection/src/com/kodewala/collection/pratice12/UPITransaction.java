package com.kodewala.collection.pratice12;

import java.util.ArrayList;
import java.util.Iterator;

public class UPITransaction {

	public static void main(String[] args) {

		ArrayList<String> upi = new ArrayList<String>();

		upi.add("SUCCESS");
		upi.add("FAILED");
		upi.add("PENDING");
		upi.add("SUCCESS");
		upi.add("FAILED");

		System.out.println("Original Transctions:");

		for (String status : upi) {
			System.out.println(status);
		}

		Iterator<String> itr = upi.iterator();

		while (itr.hasNext()) {
			String status = itr.next();
			if (status.equals("FAILED")) {
				itr.remove();
			}
		}
		System.out.println("\nUpdate Transction");

		for (String status : upi) {

			System.out.println(status);
		}
	}
}
