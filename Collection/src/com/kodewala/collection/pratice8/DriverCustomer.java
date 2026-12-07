package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class DriverCustomer {

	public static void main(String[] args) {

		LinkedHashSet<Customer> customers = new LinkedHashSet<>();

		customers.add(new Customer(101, "Rahul"));
		customers.add(new Customer(102, "Amit"));
		customers.add(new Customer(103, "Rohit"));
		customers.add(new Customer(101, "Rahul"));
		customers.add(new Customer(104, "Karan"));

		for (Customer c : customers) {
			System.out.println(c.customerId + " " + c.customerName);
		}

	}
}
