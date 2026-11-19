package com.kodewala.interface3;

public class CardPayment implements IPayment {

	@Override
	public int makePayment(int amount, int discount) {
		int finalAmount = amount + (amount * 2) / 100;
		return finalAmount;
	}

	@Override
	public void paymentStatus(String status) {
		System.out.println("Card Payment Status:" + status);
	}

}