package com.kodewala.pratice3;

import com.kodewala.inte8.Booking;
import com.kodewala.inte8.SearchResult;

public class RapidoBooking implements ICabBooking {

	@Override
	public Booking bookCab() {
	    Booking booking = new Booking();
	    booking.setBookingId("103");
	    booking.setPassengerName("Amit");
	    booking.setSource("BTM Layout");
	    booking.setDestination("Skilk Bord");
	    booking.BookingStatus("CONIRMED");
	    booking.BookingStatus("CONFIRMED");
	    booking.setfare(101.0);
		return booking;
	}

	@Override
	public void cancleBooking() {
		System.out.println("Rapido booking canclled");
		
	}

	@Override
	public Booking checkBookingStatus() {
		
		return null;
	}

	@Override
	public SearchResult searchCab() {
		SearchResult result = new SearchResult();
		
		result.setCabType("Rapido Bike");
		result.setEstimatedFare(1000.2);
		return result;
	} 
	public void autoAssignDriver() {
		System.out.println("RapidoBooking.autoAssignDriver");
	}

}
