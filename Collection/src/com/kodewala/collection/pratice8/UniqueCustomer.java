package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class UniqueCustomer {

	public static void main(String[] args) {

		LinkedHashSet<Integer> customer = new LinkedHashSet<>();

		customer.add(1001);
		customer.add(1002);
		customer.add(1001);
		customer.add(1004);
		customer.add(1005);

		for (Integer id : customer) {
			System.out.println(id);
		}

	}
}
