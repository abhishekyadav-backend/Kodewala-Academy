package com.kodewala.pratice1;

public class FlightBooking implements ITax {

	@Override
	public int  calculateTax(int amount) {
		
		int tax  = (amount*5)/100;
		
		return tax;
		
	}

}
