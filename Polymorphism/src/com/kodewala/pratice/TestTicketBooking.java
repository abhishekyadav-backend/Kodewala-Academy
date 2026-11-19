package com.kodewala.pratice;

public class TestTicketBooking {
 public static void main(String[] args) {
	
	 TicketBooking t1 = new MovieTicket();
	  t1.calculatePrice();
	  System.out.println("-------------");
	  
	  TicketBooking t2 = new TrainTicket();
	  t2.calculatePrice();
	  
}
}
