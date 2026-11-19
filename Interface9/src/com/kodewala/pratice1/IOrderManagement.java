package com.kodewala.pratice1;

public interface IOrderManagement {

	default void placeOrder() {
		validateOrder();
		System.out.println("Order Placed Successfully");
	}

	default void cancelOrder() {
		validateOrder();
		System.out.println("Order Cancelled Successfully");
	}

	private void validateOrder() {
		System.out.println("Order Validation Successful");
	}

	private static void checkReportPermission() {
		System.out.println("Report Permission Verified");
	}

	static void generateOrderReport() {
		checkReportPermission();
		System.out.println("Order Report Generated");
	}
}
