package com.kodewala.pratice2;

public interface IRailway {
	void bookTicket(String passangerName);

	static void bookingRules() {
		System.out.println("Ticket cancellation change are applicable as per railway rules");

	}
}
