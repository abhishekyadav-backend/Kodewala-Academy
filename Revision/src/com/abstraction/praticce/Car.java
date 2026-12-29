package com.abstraction.praticce;

public class Car extends Vehicle {

	public Car(String name) {
		super(name);
	}

	@Override
	public void start() {
		System.out.println(getName() + "starts with a button");
	} 
	public static void main(String[] args) {
		Vehicle []vehicles = {new Bike("Pulsar"),new Car("Creta")};
		
		for(Vehicle vehicle : vehicles) {
			vehicle.start();
			vehicle.stop();
		}
	}
}
