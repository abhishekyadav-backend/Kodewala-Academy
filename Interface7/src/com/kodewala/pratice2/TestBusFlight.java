package com.kodewala.pratice2;

public class TestBusFlight {
	public static void main(String[] args) {
		
		IDiscount d1 = new BusBooking();
		IDiscount d2 = new FlightBooking();

		int busFare = d1.calculateDiscount(1000);
		int flightFare = d2.calculateDiscount(1000);
		
		System.out.println("Bus Final Fare:0" + busFare);
		System.out.println("Flight Final Fare:" + flightFare);
	}
}
