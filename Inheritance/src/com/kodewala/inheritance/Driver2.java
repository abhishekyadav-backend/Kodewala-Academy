package com.kodewala.inheritance;

public class Driver2 {
	public static void main(String[] args) {
		Product product = new Product("Iphone", "this is an Iphone", 10, "In-stock");
		product.viewProductDetails();

		ElectronicProduct electronicProduct = new ElectronicProduct("Iphone", "this is an Iphone ", 10, "In-stock", true,2);
		electronicProduct.viewProductDetails();
	}
}
