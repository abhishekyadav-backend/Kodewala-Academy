package com.abstraction.praticce;

public abstract class Vehicle {

	private String name;

	public Vehicle(String name) {

		this.name = name;
	}

	public String getName() {
		return name;
	}

	public abstract void start();

	public void stop() {
		System.out.println(name + "stopped");
	}
}
