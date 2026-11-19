package com.kodewala.inheritance;

public class Product {
	//Generice product detail(Common for all product)
	String productname;
	String description;
	int quantity;
	String status;

	public Product(String productname, String description, int quantity, String statu) {
		super();
		this.productname = productname;
		this.description = description;
		this.quantity = quantity;
		this.status = status;
	}
	public void viewProductDetails() {
		System.out.println(productname);
		System.out.println(description);
		System.out.println(quantity);
		System.out.println(status);
	}
}
