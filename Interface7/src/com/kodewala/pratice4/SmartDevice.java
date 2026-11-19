package com.kodewala.pratice4;

public class SmartDevice implements ILight, IFan {

	@Override
	public void startFan() {
		System.out.println("Fan is turned ON");

	}

	@Override
	public void stopFan() {
		System.out.println("Fan is turned OFF");
	}

	@Override
	public void turnOn() {
		System.out.println("Light is turned ON ");

	}

	@Override
	public void turnOff() {
		System.out.println("light is turned OFF");
	}

}
