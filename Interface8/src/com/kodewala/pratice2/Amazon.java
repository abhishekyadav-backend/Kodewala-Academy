package com.kodewala.pratice2;

public class Amazon implements IShopping {

	@Override
	public void placeOrder(int amount) {
		System.out.println("Order placed successfully  Amount:" + amount);

	}

	@Override
	public void deliveryStatus() {
		System.out.println("Amazon:Your order will be deliver tomorrow");
	}

}
