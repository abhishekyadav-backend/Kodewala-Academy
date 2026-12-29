package com.ecapsulation;

import java.security.PublicKey;

public class Product {

	private final int productId;
	private final String name;
	private double price;
	private int stock;

	public Product(int productId, String name) {
		super();
		this.productId = productId;
		this.name = name;
	}

	public int getproductId() {
		return productId;
	}

	public String getName() {
		return name;
	}

	public double getprice() {
		return price;
	}

	public void setPrice(double price) {

		if (price > 0) {
			this.price = price;
		} else {
			System.out.println("invalid price:" + price);
		}

	}

	public int getstock() {
		return stock;
	}

	public void restock(int qty) {

		if (qty > 0) {
			stock += qty;
		} else {
			System.out.println("Invalide restock quntity" + qty);
		}
	}

	public void sell(int qty) {
		if (qty <= 0) {
			System.out.println("Invalid sell quantity: " + qty);
		} else if (qty > stock) {
			System.out.println("Not enough stock");
		} else {
			stock -= qty;
		}
	}

	public static void main(String[] args) {

		Product p = new Product(1, "Keyboard");

		p.setPrice(500);
		p.restock(20);
		p.sell(5);
		p.sell(50); // rejected
		p.restock(-10); // rejected

		System.out.println("Product ID: " + p.getproductId());
		System.out.println("Name: " + p.getName());
		System.out.println("Price: " + p.getprice());
		System.out.println("Stock: " + p.getstock());
	}
}
