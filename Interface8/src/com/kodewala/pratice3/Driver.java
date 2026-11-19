package com.kodewala.pratice3;

public class Driver {
	public static void main(String[] args) {

		ICabBooking booking1 = new OlaBooking();
		ICabBooking booking2 = (ICabBooking) new UberBooking();
		ICabBooking booking3 = new RapidoBooking();

		booking1.autoAssignDriver();
		booking2.autoAssignDriver();
		booking3.autoAssignDriver();
	}
}
