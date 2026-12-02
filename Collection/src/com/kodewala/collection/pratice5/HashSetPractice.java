package com.kodewala.collection.pratice5;

import java.util.HashSet;
import java.util.Set;

public class HashSetPractice {

	public static void main(String[] args) {

		Set<Integer> customerId = new HashSet<Integer>();

		customerId.add(101);
		customerId.add(102);
		customerId.add(103);
		customerId.add(104);
		customerId.add(105);

		System.out.println("Unique Customer IDs:" + customerId);
		System.out.println("Total Customer:" + customerId.size());

		System.out.println("Customer 103 Exists:" + customerId.contains(103));

	}
}
