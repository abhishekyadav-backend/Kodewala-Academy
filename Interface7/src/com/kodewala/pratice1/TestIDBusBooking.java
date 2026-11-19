package com.kodewala.pratice1;

public class TestIDBusBooking {
  
	public static void main(String[] args) {
		BusBooking booking  = new BusBooking(); 
		
		int result  = booking.calculateDiscount(1000, 10);
		
		System.out.println("Final bus Fare:"+ result);
	}
}
