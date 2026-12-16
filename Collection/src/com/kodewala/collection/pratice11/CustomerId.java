package com.kodewala.collection.pratice11;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;

public class CustomerId {

	public static void main(String[] args) {

		LinkedHashSet<Integer> customers = new LinkedHashSet<Integer>();

		customers.add(501);
		customers.add(502);
		customers.add(503);
		customers.add(501);
		customers.add(504);
		customers.add(504);
		customers.add(502);

		Iterator<Integer> itr = customers.iterator();

		System.out.println("Customer IDs:");

		while (itr.hasNext()) {

			Integer id = itr.next();
			System.out.println(id);
		}
		System.out.println("Total unique customer:" + customers.size());
	}
}
