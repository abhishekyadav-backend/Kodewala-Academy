package com.kodewala.pratice4;

public interface IRefund {

	void processRefund(double amount);

	default void refundStatus() {
		System.out.println("Refund Successful");
	}
}
