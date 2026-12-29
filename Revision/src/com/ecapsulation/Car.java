package com.ecapsulation;

public class Car {

	private String brand;
	private int speed;

	public Car(String brand) {

		this.brand = brand;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getSpeed() {
		return speed;
	}

	public void accelerate(int value) {
		if (value > 0) {
			speed += value;
		} else {
			System.out.println("Invalid value:" + value);
		}
	}

	public void brake(int value) {

		if (value <= 0) {
			System.out.println("Invalid value:" + value);
		} else if (value >= speed) {
			speed = 0;
		} else {
			speed -= value;
		}
	}

	public static void main(String[] args) {
		Car c = new Car("Tata");
		
		c.accelerate(60);
		System.out.println("Barand:"+c.getBrand());
		
		
		c.brake(20);
		System.out.println("After brake :"+c.getSpeed());
		
		c.brake(100);
		System.out.println("After hard brake:"+c.getSpeed());
	}
}
