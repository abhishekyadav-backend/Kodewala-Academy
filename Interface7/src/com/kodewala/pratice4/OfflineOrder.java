package com.kodewala.pratice4;

public class OfflineOrder implements IOrder {

	@Override
	public void placeOrder(int orderId, String productName) {
		System.out.println("Place OrderId:" + orderId);
		System.out.println("Place Order ProductName:" + productName);

	}

	@Override
	public void cancleOrder(int orderId) {
		System.out.println("Cancle OrderID:" + orderId);
	}

	@Override
	public void trackOrder(int orderId) {
		System.out.println("TrackOrder:" + orderId);
	}

}
