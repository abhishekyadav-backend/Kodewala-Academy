package com.kodewala.pratice1;

public class ShoppingMall implements IDiscount2 {

	@Override
	public int calculateDiscount(int amount, int rate) {
		int discount = (amount*rate)/100;
		int finalAmount = amount - discount;
		return finalAmount;
	}

}
