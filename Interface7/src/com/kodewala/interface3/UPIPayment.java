package com.kodewala.interface3;

public class UPIPayment implements IPayment {

	@Override
	public int makePayment(int amount, int discount) {
		int finalAmount = amount - discount / 100;
		return finalAmount;
	}

	@Override
	public void paymentStatus(String status) {
		System.out.println("UPI Payment Status:" + status);
	}

}
