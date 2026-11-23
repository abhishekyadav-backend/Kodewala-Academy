package com.kodewala.exception.pratice4;

public class ProductService2 {

	public void findProductById(int productId) throws ProductNotFoundException {

		if (productId == 101) {
			System.out.println("product Found:Laptop");
		} else if (productId == 102) {
			System.out.println("Product Found:Mobile");
		} else if (productId == 103) {
			System.out.println("Product Found:Keybord");
		} else {
			throw new ProductNotFoundException("product not found with ID:" + productId);
		}

	}
}
