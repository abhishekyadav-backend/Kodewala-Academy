package com.kodewala.collection.pratice6;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

		Set<Integer> customerIds = new HashSet<>();
		customerIds.add(102);
		customerIds.add(101);
		customerIds.add(105);
		customerIds.add(102);
		customerIds.add(103);
		customerIds.add(101);
		customerIds.add(104);
		// customerIds.add(102);

		System.out.println("Customer ID:" + customerIds);
		System.out.println("Size:" + customerIds.size());

		Set<String> name = new HashSet<String>();
		name.add("Abhi");
		name.add("Aman");
		name.add("Abhishek");
		System.out.println(name);
	}
}
