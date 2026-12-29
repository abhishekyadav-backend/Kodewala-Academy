package com.polymorphisam;

public class Vehical {

	void run() {
		System.out.println("Vehical is running");
	}
}

class Bike extends Vehical {

	@Override
	void run() {
		System.out.println("Bike is running on two wheels");
	}
}

class Car extends Vehical {
	@Override
	void run() {
		System.out.println("Car is running on four wheels");
	}

	public static void main(String[] args) {

		Vehical v;

		v = new Vehical();
		v.run();

		v = new Bike();
		v.run();

		v = new Car();
		v.run();
	}
}
