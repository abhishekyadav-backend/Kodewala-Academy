package com.kodewala.collection.pratice11;

import java.util.ArrayList;
import java.util.ListIterator;

public class CustomerRecords {

	public static void main(String[] args) {

		ArrayList<String> customer = new ArrayList<>();

		customer.add("Rahul");
		customer.add("Amit");
		customer.add("Priya");
		customer.add("Neha");

		ListIterator<String> itr = customer.listIterator();
		System.out.println("Forward Direction");

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("\nBackward Direction:");

		while (itr.hasPrevious()) {

			System.out.println(itr.previous());
		}
	}
}
