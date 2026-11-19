package com.kodewala.inte8;
import java.time.LocalDateTime;

public class Booking {
	
	private String bookingId;
	private String status;
	private String passengerName;
	private String source;
	private String destination;
	private LocalDateTime bookingDate;
	private LocalDateTime journeyDate;
	private double ticketPrice;
	private String paymentStatus;
	private String seatNumber;
	private double fare;

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(int id) {
		this.bookingId = bookingId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public LocalDateTime getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDateTime bookingDate) {
		this.bookingDate = bookingDate;
	}

	public LocalDateTime getJourneyDate() {
		return journeyDate;
	}

	public void setJourneyDate(LocalDateTime journeyDate) {
		this.journeyDate = journeyDate;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	public String getBookingStatus( ) {
		
		return getBookingStatus();
		
	}

	public void BookingStatus(String bookingStatus) {
		this.status = bookingStatus;
	}
	public double getFare() {
		return getFare();
	}
	public double setfare(double fare) {
		
	 return fare;
	}

	public void setFare(double fare) {
		this.fare = fare;
	}

	public String setBookingId(String bookingId) {
		return bookingId;
	}
}
