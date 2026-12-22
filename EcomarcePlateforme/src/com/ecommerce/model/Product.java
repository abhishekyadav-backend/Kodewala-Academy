package com.ecommerce.model;

public class Product {
    
	// Private data
	private int productId;
	private String productName;
	private String category;
	private double price;
	private int quantity;
	private String brand;

	public Product(int productId, String productName, String category, double price, int quantity,
			String brand) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.brand = brand;
	}

	// getter & setter
	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getCategory() {
		return category;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	

	// Getter
	public int getQuantity() {
	    return quantity;
	}

	// Setter
	public void setQuantity(int quantity) {
	    this.quantity = quantity;
	}
	

	public String getBrand() {
		return brand;
	}

	public void setBarand(String brand) {
		this.brand = brand;
	}
}
