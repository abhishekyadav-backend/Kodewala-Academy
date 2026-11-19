package com.kodewala.pratice2;

public class FlightBooking  implements IDiscount{

	@Override
	public int calculateDiscount(int amount) {
		int discount = (amount*10)/100;
		return amount - discount;
	}

}
