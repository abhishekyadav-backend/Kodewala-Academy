package com.kodewala.pratice;

class TicketBooking {
 void calculatePrice() {
	 System.out.println("Normal price");
 }
}
class MovieTicket extends TicketBooking{
	@Override
	void calculatePrice() {
		System.out.println("Movie Ticket: Rs.250");
	}
}
class TrainTicket extends TicketBooking{
	@Override
	void calculatePrice() {
		System.out.println("Train ticket:RS.50");
	}
} 