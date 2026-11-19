package com.kodewala.pratice;

public class Room {
	void calculateFare() {
		System.out.println("Calculate room price");
	}
}

class DeluxeRoom extends Room {
	@Override
	void calculateFare() {
		System.out.println("Delux room price: Rs.3000 per night");
	}
}