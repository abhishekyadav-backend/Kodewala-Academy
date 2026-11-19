package com.kodewala.constructor5;

public class ElectroniceProduct extends Product{

	
	int warranty;

	public ElectroniceProduct(String _name, int _price, String _productId, int warranty) {
		super(_name, _price, _productId);
		this.warranty = warranty;
	}
	
	

	
}
