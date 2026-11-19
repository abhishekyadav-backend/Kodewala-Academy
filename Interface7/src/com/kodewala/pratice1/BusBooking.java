package com.kodewala.pratice1;

public class BusBooking implements IDiscount {

	@Override
	public int  calculateDiscount(int amount, int rate) {
		int discount = (amount*rate)/100;
		
		int  finalfare = amount - discount;
		
		return finalfare ;
	}

	

}