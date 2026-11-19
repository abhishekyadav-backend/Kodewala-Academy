package com.kodewala.pratice4;

public class TrianBooking implements IBooking {

	@Override
	public void bookingTicket(String passengername) {
		System.out.println("Train ticket booked for :" + passengername);

	}

	@Override
	public void cancleTicket(int ticketId) {
		System.out.println("Train ticket cancelled.TicketID:" + ticketId);

	}

}
