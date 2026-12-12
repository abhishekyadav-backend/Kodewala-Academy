package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class MapPratice10 {

	public static void main(String[] args) {

		Map<Integer, String> customer = new HashMap<Integer, String>();

		customer.put(101, "Rahul");
		customer.put(102, "Amit");

		customer.putIfAbsent(101, "Suresh");
		customer.putIfAbsent(103, "Rohit");

		System.out.println("All Customers:" + customer);

		System.out.println("Customer 101 : " + customer.get(101));

		System.out.println("Customer 103 : " + customer.get(103));   
		
	}
}
