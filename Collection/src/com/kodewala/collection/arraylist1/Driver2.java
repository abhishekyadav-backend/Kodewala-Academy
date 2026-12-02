package com.kodewala.collection.arraylist1;

import java.util.ArrayList;

public class Driver2 {

	public static void main(String[] args) {

		ArrayList<String> learners = new ArrayList<String>();

		// Storing the data
		learners.add("Gautam");
		learners.add("Abhi");
		learners.add("Aman");
		learners.add("Gautam");
		learners.add("Aman");
		learners.add("Gautam");
		learners.add(null);
		learners.add(null);

		// read the data from container // arraylist
		System.out.println(learners);
	}
}
