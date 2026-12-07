package com.kodewala.linkedhashset1;

import java.util.Set;
import java.util.TreeSet;

public class Driver2 {

	public Driver2() {
		super();
	}

	public static void main(String[] args) {

		Set<String> cities = new TreeSet<String>(); // O(log N)

		cities.add("BLR");
		cities.add("Chennai");
		cities.add("AHM"); // compareTo methode -----> int

		// zero ----> same
		// -ve ------> first one is smaller
		// +ve ------> first one is large

		System.out.println(cities);
	}
}
