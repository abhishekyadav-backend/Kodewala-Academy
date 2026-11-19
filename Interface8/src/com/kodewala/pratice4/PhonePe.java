package com.kodewala.pratice4;

public class PhonePe implements IPayment, IRefund, ITransaction {
	
	@Override
	public void processPayment(double amount) {

		if (validatePayment(amount)) {
			System.out.println("PhonePe Payment Processing: " + amount);

			generateTransactionId();

			System.out.println("Payment Successful");
		}
	}

	@Override
	public void processRefund(double amount) {
		System.out.println("Refund Processing: " + amount);
		refundStatus();
	}

	@Override
	public void getTransactionDetails() {
		System.out.println("PhonePe Transaction Details");
	}
}
