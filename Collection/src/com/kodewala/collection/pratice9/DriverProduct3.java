package com.kodewala.collection.pratice9;

import java.util.TreeSet;

public class DriverProduct3 {

	public static void main(String[] args) {

		TreeSet<Product3> products = new TreeSet<Product3>();

		products.add(new Product3(101, "Laptop", 50000, 10));
		products.add(new Product3(102, "Mobile", 20000, 20));
		products.add(new Product3(103, "Tablet", 30000, 15));
		products.add(new Product3(104, "Monitor", 50000, 5));
		products.add(new Product3(105, "Keyboard", 20000, 10));
		products.add(new Product3(106, "Mouse", 30000, 15));
		products.add(new Product3(107, "Printer", 50000, 5));
		
		for(Product3 p:products) {
			System.out.println(p);
		}
	}
}
