package com.kodewala.interface3;

public class AmazonShopping implements IDiscount {

	@Override
	public int calculateDiscount(int amount, int rate) {
		int discount = (amount * rate) / 100;
		int totalamount = amount - discount;
		return totalamount;
	}

	@Override
	public void displayOffer(String offer) {
		System.out.println("Amazon Offer:" + offer);

	}

}
