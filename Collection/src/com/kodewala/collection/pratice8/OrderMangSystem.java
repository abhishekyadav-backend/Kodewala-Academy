package com.kodewala.collection.pratice8;

import java.util.LinkedHashSet;

public class OrderMangSystem {

	public static void main(String[] args) {

		LinkedHashSet<Integer> order = new LinkedHashSet<Integer>();

		order.add(101);
		order.add(102);
		order.add(103);
		order.add(101);
		order.add(104);
		order.add(102);
		order.add(105);

		System.out.println("Is product is Available?" + order.size());
		System.out.println(order.contains(103));

		System.out.println("\nProduct IDs:");
		for (Integer id : order) {
			System.out.println(id);
		}
	}
}
