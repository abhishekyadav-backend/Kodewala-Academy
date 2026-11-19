package com.kodewala.pratice1;

public class HotelBooking  implements IBooking {

	
	
	@Override
	public void bookingRoom(String name) {
		System.out.println("Room is booked successfully");
		System.out.println("Customer Name:"+name);
	}

	@Override
	public void cancelRoom(int bookingId) {
		System.out.println("Booking cancelled successfully");
		System.out.println("Booking ID:"+bookingId);
	}

}
