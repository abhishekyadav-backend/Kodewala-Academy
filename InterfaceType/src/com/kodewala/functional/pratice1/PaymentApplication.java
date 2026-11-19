package com.kodewala.functional.pratice1;

public class PaymentApplication {

	public static void main(String[] args) {

		IPayment creditCardIPayment = (amount) -> {
			System.out.println("Credit Card Payment:" + amount);
		};
		IPayment upi = (amount) -> {
			System.out.println("UPI Payment:" + amount);
		};
		creditCardIPayment.processPayment(5000);
		upi.processPayment(25000);
	}
}
