package com.kodewala.constructor.practice;

public class ProductDriver {

	public static void main(String[] args) {

		System.out.println("Product  2");
		Product p1 = new Product("Laptop", 345, "Gaming Laptop", 5);
		System.out.println(p1.productName);
		System.out.println(p1.price);
		System.out.println(p1.decription);
		System.out.println(p1.quantity);

		System.out.println("Product  2");
		Product p2 = new Product("Keyboard", "Mechanical Keyboard");
		System.out.println(p2.productName);
		System.out.println(p2.price);
		System.out.println(p2.decription);
		System.out.println(p2.quantity);

		Product p3 = new Product();

		System.out.println("\nProduct 3:");
		System.out.println("Product Name: " + p3.productName);
		System.out.println("Price: " + p3.price);
		System.out.println("Description: " + p3.decription);
		System.out.println("Quantity: " + p3.quantity);
	}
}
