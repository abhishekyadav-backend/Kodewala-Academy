package com.kodewala.exception.pratice3;

public class PaymentService {

	public void processPayment(String amount) {

		int paymentAmount = Integer.parseInt(amount);

		if (paymentAmount <= 0) {
			throw new IllegalArgumentException("Invalid payment amount");
		} 
		System.out.println("Payment Amount:"+paymentAmount);
		if (paymentAmount > 50000) {
			System.out.println("Payment limit exceeded");
		} else {
			System.out.println("Payment processed successfuly");
		}
	}
}
