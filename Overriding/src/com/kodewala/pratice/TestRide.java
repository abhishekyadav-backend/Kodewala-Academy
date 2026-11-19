package com.kodewala.pratice;

public class TestRide {
	public static void main(String[] args) {
		Ride ride1 = new BikeRide();
		Ride ride2   = new CareRide();
		
		ride1.calculateFare();
		ride2.calculateFare();
	}
}
