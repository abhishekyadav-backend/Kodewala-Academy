package com.kodewala.collection.pratice7;

import java.util.HashSet;

public class RemoveCustomer {

	public static void main(String[] args) {

		HashSet<Integer> customerId = new HashSet<>();

		customerId.add(1001);
		customerId.add(1002);
		customerId.add(1003);
		customerId.add(1004);
		customerId.add(1005);

		boolean result = customerId.remove(1003);

		System.out.println(customerId);
		System.out.println("Size:" + customerId.size());
		System.out.println(result);
	}
}
