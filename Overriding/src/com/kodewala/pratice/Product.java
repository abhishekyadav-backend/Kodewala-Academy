package com.kodewala.pratice;

class Product {
	void calculateDiscount() {
		System.out.println("General product discount");
	}
}

class Electronics extends Product {
	@Override
	void calculateDiscount() {
		System.out.println("Electronics discount:10%");
	}
}

class Colthing extends Product {
	@Override
	void calculateDiscount() {
		System.out.println("Clothing discount :20%");
	}
}