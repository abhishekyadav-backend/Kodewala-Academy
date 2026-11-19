package com.kodewala.pratice4;

public class BusBooking implements IBooking {

	@Override
	public void bookingTicket(String passengername) {

		System.out.println("Bus ticket booked for:" + passengername);
	}

	@Override
	public void cancleTicket(int ticketId) {
		System.out.println("Bus ticket cancelled.TicketID:" + ticketId);

	}

}
