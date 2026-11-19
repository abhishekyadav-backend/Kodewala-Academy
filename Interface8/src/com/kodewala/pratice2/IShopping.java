package com.kodewala.pratice2;

public interface IShopping {

	void placeOrder(int amount);

	default void deliveryStatus() {

		System.out.println("Your order is on the way");
	}
}