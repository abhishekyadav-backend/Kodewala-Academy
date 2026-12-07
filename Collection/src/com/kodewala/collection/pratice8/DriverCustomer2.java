package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class DriverCustomer2 {

	public static void main(String[] args) {

		LinkedHashSet<Customer2> customer = new LinkedHashSet<Customer2>();

		customer.add(new Customer2(101, "Rahul"));
		customer.add(new Customer2(102, "Amit"));
		customer.add(new Customer2(103, "Rohit"));
		customer.add(new Customer2(104, "Karan"));

		customer.remove(new Customer2(102, "Amit"));

		customer.add(new Customer2(102, "Amit kumar"));
		
		for (Customer2 c : customer) {
			System.out.println(c);
		}
	}

}
