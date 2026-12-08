package com.kodewala.collection.pratice9;

public class Product implements Comparable<Product> {

	int productId;
	String productName;

	public Product(int productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}

	@Override
	public int compareTo(Product p) {

		return this.productName.compareTo(p.productName);
	}

	@Override
	public String toString() {
		return productId + " - " + productName;
	}

}
