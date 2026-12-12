package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class MapPratice2 {

	public static void main(String[] args) {

		Map<Integer, String> customer = new HashMap<>();

		customer.put(101, "Rahul");
		customer.put(102, "Amit");
		customer.put(101, "Suresh ");

		System.out.println(customer);
		System.out.println("Customer 101:" + customer.get(101));
	}
}
