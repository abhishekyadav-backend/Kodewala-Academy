package com.kodewala.pratice3;

import com.kodewala.inte8.Booking;
import com.kodewala.inte8.SearchResult;

public class OlaBooking implements ICabBooking {

	@Override
	public Booking bookCab() {
		 Booking booking = new Booking();
		 
		 booking.setBookingId("101");
		 booking.setPassengerName("Abhishek");
		 booking.setSource("BTM Layout");
		 booking.setDestination("Electronic city");
		 booking.BookingStatus("CONFIRMED");
		 
		return booking;
	}

	@Override
	public void cancleBooking() {
		System.out.println("Ola booking canclled");
		
	}

	@Override
	public Booking checkBookingStatus() {
		System.out.println("Ola booking canclled");
		return bookCab();
	}

	@Override
	public SearchResult searchCab() {
		SearchResult result = new SearchResult();
		
		result.setCabType("Ola Mini");
		result.setEstimatedFare(5000);
		
		return result;
	}
	public  void autoAssignDriver() {
		System.out.println("OlaBooking.autoAssignDriver");
	}

}
