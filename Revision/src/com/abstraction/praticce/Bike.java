package com.abstraction.praticce;

public class Bike extends Vehicle {

	public Bike(String name) {
		super(name);

	}

	@Override
	public void start() {
		System.out.println(getName() + "starts with kick");
	}
}
