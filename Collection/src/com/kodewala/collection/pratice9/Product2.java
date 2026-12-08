package com.kodewala.collection.pratice9;

public class Product2 implements Comparable<Product2> {

	int productId;
	String productName;
	int price;

	public Product2(int productId, String productName, int price) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}

	@Override
	public int compareTo(Product2 p) {

		int result = this.productName.compareTo(p.productName);

		if (result == 0) {
			return Integer.compare(this.productId, p.productId);
		}
		return result;
	}

	@Override
	public String toString() {

		return productId + "-" + productName + " -" + price;
	}

	
}
