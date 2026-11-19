package com.kodewala.inheritance.pratice;

public class VehicalTest {
	public static void main(String[] args) {
		Car c = new Car();

		c.brand = "Tata";
		c.price = 80000;
		c.model = "Nexon";
		c.fueltype = "Petrol";

		c.displayVehicalDetails();
		c.displayCarDetail();
	}
}
