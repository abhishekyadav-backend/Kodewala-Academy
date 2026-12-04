package com.kodewala.collection.hashset2;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

		Customer c1 = new Customer("Abhishek", "Kumar", "abhi@gmail.com");
		Customer c2 = new Customer("Abhi", "Kumar", "Abhi@gmail.com");
		Customer c3 = new Customer("Abhishek", "Kumar", "abhi@gmail.com");

		System.out.println(c1.equals(c3));
		System.out.println(c1.hashCode() + "  " + c3.hashCode());

		Set<Customer> customers = new HashSet<Customer>();

		customers.add(c1);
		customers.add(c2);
		customers.add(c3);

		System.out.println(customers.size());
	}
}
