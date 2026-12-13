package com.kodewala.constructor.practice;

public class Product {

	String productName;
	double price;
	String decription;
	int quantity;

	public Product(String productName, double price, String decription, int quantity) {
		super();
		this.productName = productName;
		this.price = price;
		this.decription = decription;
		this.quantity = quantity;
	}

	public Product(String productName, String decription) {

		this.productName = productName;
		this.decription = decription;

	}

	public Product() {
	//	this.productName = "Mouse";
	}
}
