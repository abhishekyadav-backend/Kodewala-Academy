package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class DriverProduct2 {

	public static void main(String[] args) {

		TreeSet<Product2> products = new TreeSet<Product2>();

		products.add(new Product2(105, "Mobile", 20000));
		products.add(new Product2(101, "Mobile", 50000));
		products.add(new Product2(103, "Mobile", 250000));
		products.add(new Product2(102, "Mobile", 30000));
		products.add(new Product2(104, "Mobile", 60000));
		products.add(new Product2(106, "Mobile", 50000));

		for (Product2 p : products) {
			System.out.println(p);
		}
	}
}
