package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {

		ArrayList<String> products = new ArrayList<String>();

		// Adding elements
		
		products.add("Laptop");
		products.add("Smartphone");
		products.add("Headphone");

		System.out.println("Electronice product:" + products); // printing the list

		System.out.println("First product:" + products.get(0)); // Accesing elements by index

		products.remove("Smartphone"); // removing an element
		System.out.println("After removing Smartphone:" + products);

		System.out.println("Total products:" + products.size()); // Checking size
	}
}
