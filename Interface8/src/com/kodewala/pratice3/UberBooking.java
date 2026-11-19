package com.kodewala.pratice3;

import com.kodewala.inte8.Booking;
import com.kodewala.inte8.SearchResult;

public class UberBooking implements ICabBooking {

	@Override
	public Booking bookCab() {
		Booking booking = new Booking();
		
		booking.setBookingId(102);
		booking.setPassengerName("Rahul");
		booking.setSource("BATM Layout");
		booking.setDestination("Marathahalli");
		booking.BookingStatus("COMFIRMED");
		booking.setFare(300.0);
		return null;
	}

	@Override
	public void cancleBooking() {
		System.out.println("Uber booking cancelled");
		
	}

	@Override
	public Booking checkBookingStatus() {
		
		return bookCab();
	}

	@Override
	public SearchResult searchCab() {
		SearchResult result = new SearchResult();
		    result.setEstimatedFare(300);
		return result;
	}

}
