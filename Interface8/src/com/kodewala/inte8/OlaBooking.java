package com.kodewala.inte8;

import com.kodewala.pratice3.ICabBooking;

public class OlaBooking implements ICabBooking {

	@Override
	public Booking bookCab() {
		Booking booking = new Booking();
		
		booking.setBookingId("101");
		booking.setPassengerName("Abhishek");
		booking.setSource("BTM Layout");
		booking.setDestination("Electronice City");
		booking.setStatus("CONFIRMED");
		booking.setFare(5000);
		return null;
	}

	@Override
	public void cancleBooking() {
		System.out.println();
		
	}

	@Override
	public Booking checkBookingStatus() {
		
		return null;
	}

	@Override
	public SearchResult searchCab() {
		
		return null;
	}

}
