package com.kodewala.interface3;

public class FlipkartShopping  implements IDiscount{

	@Override
	public int calculateDiscount(int amount, int rate) {
		int discount = (amount*rate)/100;
		int finalAmount = amount - discount-50;
		return finalAmount;
	}

	@Override
	public void displayOffer(String offer) {
		System.out.println("Flipkart Offer:"+ offer);
	}

}
