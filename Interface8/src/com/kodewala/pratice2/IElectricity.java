package com.kodewala.pratice2;

public interface IElectricity {
	void calculateBill(int units);

	default void customerNotification() {
		System.out.println("Your electricity bill hass been generateed");

	}

	static void electricityRule() {
		System.out.println("Electrice rule :pay your bill before the due data");
	}
}
