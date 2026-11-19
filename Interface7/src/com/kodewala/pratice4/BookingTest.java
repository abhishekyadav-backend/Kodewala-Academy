package com.kodewala.pratice4;

public class BookingTest {
	public static void main(String[] args) {

		BusBooking b1 = new BusBooking();
		b1.bookingTicket("Abhi");
		b1.cancleTicket(101);

		TrianBooking t1 = new TrianBooking();
		t1.bookingTicket("Rahul");
		t1.cancleTicket(202);
	}
}
