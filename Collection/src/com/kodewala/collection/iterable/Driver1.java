package com.kodewala.collection.iterable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) {

		List<String> products = new ArrayList<String>();

		products.add("Iphone");
		products.add("Vivo");
		products.add("Iphone17");
		products.add("LG");
		products.add("Nokia");
		products.add("Iphone18");

		// for loop

		for (int index = 0; index < products.size(); index++) {

			System.out.println(products.get(index));
		}
		System.out.println("for each loop");

		// for each loop
		for (String product : products) {

			System.out.println(product);

		}
		// Using Itrator
		System.out.println("Using Iterator");

		Iterator<String> itr = products.iterator();

		while (itr.hasNext())  // check if next element is available or not ---> forward direction
		{
			String product = itr.next();
			System.out.println(product);
		}
	}
}
