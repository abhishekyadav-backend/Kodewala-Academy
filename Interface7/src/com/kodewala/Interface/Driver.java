package com.kodewala.Interface;

public class Driver {
	public static void main(String[] args) {
		FlightBooking booking = new FlightBooking();
		int result = booking.calculateDiscount(200, 20);
		System.out.println(result);
	}
}
