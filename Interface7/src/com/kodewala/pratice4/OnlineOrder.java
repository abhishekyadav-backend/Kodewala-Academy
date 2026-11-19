package com.kodewala.pratice4;

public class OnlineOrder implements IOrder {

	@Override
	public void placeOrder(int orderId, String productName) {
		System.out.println("OrderID:" + orderId);
		System.out.println("product Name:" + productName);

	}

	@Override
	public void cancleOrder(int orderId) {
		System.out.println("Cancle OrderID:" + orderId);
	}

	@Override
	public void trackOrder(int orderId) {
		System.out.println("Track orderID:" + orderId);
	}

}
