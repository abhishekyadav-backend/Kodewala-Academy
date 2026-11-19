package com.kodewala.pratice1;

public class TestITaxFlight {
 public static void main(String[] args) {
	FlightBooking  f1 = new FlightBooking();
	 int result  = f1.calculateTax(2000);
	 System.out.println("Flight Tax:"+result);
}
}
