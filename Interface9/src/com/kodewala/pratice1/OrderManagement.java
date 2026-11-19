package com.kodewala.pratice1;

public class OrderManagement implements IOrderManagement {
   
	public static void main(String[] args) {
		
		OrderManagement orderManagement = new OrderManagement();
		orderManagement.placeOrder();
		orderManagement.cancelOrder();
		IOrderManagement.generateOrderReport();
	}
}
