package com.kodewala.exception.pratice2;

public class OrderService {
 
	public void placeOrder(int quantity) {
		System.out.println("Order processing started");
		
		if ( quantity <= 0 ) {
			throw new IllegalArgumentException("Invalid product quantity");
		}
		else {
			System.out.println("Order placed successfully");
			System.out.println("Order quantity :"+quantity);
		}
	}
}
