package com.kodewala.pratice2;

public class BusBooking implements IDiscount {

	@Override
	public int calculateDiscount(int amount) {
		int discount = 50;
		return amount - discount;
	}

}
