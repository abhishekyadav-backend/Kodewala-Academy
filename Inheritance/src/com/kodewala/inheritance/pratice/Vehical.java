package com.kodewala.inheritance.pratice;

public class Vehical {
	String brand;
	double price;

	void displayVehicalDetails() {
		System.out.println("Brand Name:" + brand);
		System.out.println("Price:" + price);
	}
}

class Car extends Vehical {
	String model;
	String fueltype;

	void displayCarDetail() {

		System.out.println("Modeal:" + model);
		System.out.println("Fueltype:"+fueltype);
	}
}