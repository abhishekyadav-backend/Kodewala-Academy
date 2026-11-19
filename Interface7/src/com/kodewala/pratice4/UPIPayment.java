package com.kodewala.pratice4;

public class UPIPayment implements IPayment {

	@Override
	public void makePayment(double amount) {
		System.out.println("Credit Card Payment:" + amount);

	}

	@Override
	public void refundPayment(double amount) {
		System.out.println("Credit Card Payment:" + amount);
	}

}
