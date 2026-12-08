package com.kodewala.collection.pratice9;

public class Product3 implements Comparable<Product3> {

	int productId;
	String productName;
	int price;
	int quantity;

	public Product3(int productId, String productName, int price, int quantity) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}

	@Override
	public int compareTo(Product3 p) {

		int result = Integer.compare(p.price, this.price);
		if (result == 0) {
			result = Integer.compare(this.quantity, p.quantity);
		}
		if (result == 0) {
			result = Integer.compare(this.productId, p.productId);
		}
		return result;
	}

	@Override
	public String toString() {

		return productId + "-" + productName + "-price" + price + "-Quantity:" + quantity;
	}
}
