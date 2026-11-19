package com.kodewala.pratice1;

public interface IOrder {

	default void placeOrder() {

		validateOrder();
		System.out.println(" Order Place");

	}

	default void cancleOrder() {
		validateOrder();
		System.out.println("Order Cancelled");
	}

	private void validateOrder() {
		System.out.println("Order validation successful");

	}
}
