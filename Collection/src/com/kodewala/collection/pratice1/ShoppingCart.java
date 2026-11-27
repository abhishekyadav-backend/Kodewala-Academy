package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class ShoppingCart {
	public static void main(String[] args) {

		ArrayList<String> products = new ArrayList<String>();

		products.add("Laptop");
		products.add("Mobile");
		products.add("Headphone");
		products.add("Keyboard");
		products.add("Mouse");
		products.add("Mobile");

		System.out.println("Shoping Cart");
		System.out.println(products);
		
		System.out.println("product at index 2:"+products.get(2));
		
		System.out.println("Total product:"+products.size());

	}
}
