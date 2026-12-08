package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {

		TreeSet<Product> products = new TreeSet<Product>();

		products.add(new Product(101, "Laptop"));
		products.add(new Product(102, "Mobile"));
		products.add(new Product(103, "Monitor"));
		products.add(new Product(104, "Tablet"));
		products.add(new Product(105, "Watch"));

		for (Product p : products) {
			System.out.println(p);
		}
	}
}
