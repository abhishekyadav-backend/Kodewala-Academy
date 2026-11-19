package com.kodewala.pratice1;

public interface IPayment {

	default void processpayment() {
		System.out.println("Process Payment");
		validatePayment();
	}

	private void validatePayment() {
		System.out.println("Validate Payment:");
	}

}
