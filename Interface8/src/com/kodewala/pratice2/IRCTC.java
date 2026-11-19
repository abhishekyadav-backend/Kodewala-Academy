package com.kodewala.pratice2;

public class IRCTC implements IRailway {

	@Override
	public void bookTicket(String passangerName) {
	
		System.out.println("Ticket booked successfully for:" + passangerName);

	}

}
