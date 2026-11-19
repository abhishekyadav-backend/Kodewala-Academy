package com.kodewala.pratice4;

public interface IOrder {

	void placeOrder(int orderId, String productName);

	void cancleOrder(int orderId);

	void trackOrder(int orderId);
}
