package com.kodewala.pratice4;

public interface IPayment {
	void processPayment(double amount);

	default boolean validatePayment(double amount) {
		if (amount > 0) {
			System.out.println("payment validation Successful");
			return true;
		}
		System.out.println("Invalide Payment Amount");
		return false;
	} 
	static double calculateTransactionFee(double amount) {
		return amount *0.01;
	} 
	default void generateTransactionId() {
		System.out.println("Transcation ID Generated");
	}
}
